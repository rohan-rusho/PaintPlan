package com.pinxrp.mana;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    private EditText inputHeight, inputLength, inputWidth;
    private TextView textResult;
    private AppCompatButton btnCalculate, btnReset, btnCopy;

    // Default paint coverage (m² per liter)
    private final double PAINT_COVERAGE = 10.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputHeight = findViewById(R.id.inputHeight);
        inputLength = findViewById(R.id.inputLength);
        inputWidth  = findViewById(R.id.inputWidth);
        textResult  = findViewById(R.id.textResult);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset     = findViewById(R.id.btnReset);
        btnCopy      = findViewById(R.id.btnCopy);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String hStr = inputHeight.getText().toString().trim();
                String lStr = inputLength.getText().toString().trim();
                String wStr = inputWidth.getText().toString().trim();

                if (hStr.isEmpty() || lStr.isEmpty() || wStr.isEmpty()) {
                    textResult.setText("Please enter all wall dimensions.");
                    btnCopy.setVisibility(View.GONE);
                    return;
                }

                double height, length, width;
                try {
                    height = Double.parseDouble(hStr);
                    length = Double.parseDouble(lStr);
                    width  = Double.parseDouble(wStr);
                } catch (NumberFormatException e) {
                    textResult.setText("Invalid input. Please enter numbers only.");
                    btnCopy.setVisibility(View.GONE);
                    return;
                }

                // Total paintable area = 2*(length + width)*height (4 walls, no ceiling/floor)
                double area = 2 * (length + width) * height;

                // Paint needed = area / coverage
                double paintNeeded = area / PAINT_COVERAGE;

                String resultText = String.format(
                        "Room area to paint: %.2f m²\nPaint required: %.2f liters (coverage: %.0f m²/L)",
                        area, paintNeeded, PAINT_COVERAGE);

                textResult.setText(resultText);
                btnCopy.setVisibility(View.VISIBLE);
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputHeight.setText("");
                inputLength.setText("");
                inputWidth.setText("");
                textResult.setText("");
                btnCopy.setVisibility(View.GONE);
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String res = textResult.getText().toString();
                android.content.ClipboardManager clipboard = (android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                android.content.ClipData clip = android.content.ClipData.newPlainText("Paint Estimate", res);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(MainActivity.this, "Result copied!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}