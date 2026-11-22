package com.tru.truverse;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etName, etTruId, etEmail, etPassword;
    private AutoCompleteTextView actvCourse, actvYear;
    private ChipGroup chipGroupClubs;
    private MaterialButton btnSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupDropdowns();
        setupListeners();
    }

    private void initializeViews() {
        etName = findViewById(R.id.etName);
        etTruId = findViewById(R.id.etTruId);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        actvCourse = findViewById(R.id.actvCourse);
        actvYear = findViewById(R.id.actvYear);
        chipGroupClubs = findViewById(R.id.chipGroupClubs);
        btnSignup = findViewById(R.id.btnSignup);
    }

    private void setupDropdowns() {
        String[] courses = getResources().getStringArray(R.array.course_options);
        ArrayAdapter<String> courseAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_dropdown_item_1line, courses
        );
        actvCourse.setAdapter(courseAdapter);

        String[] years = getResources().getStringArray(R.array.year_options);
        ArrayAdapter<String> yearAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_dropdown_item_1line, years
        );
        actvYear.setAdapter(yearAdapter);
    }

    private void setupListeners() {
        btnSignup.setOnClickListener(v -> {
            String name = etName.getText() != null ? etName.getText().toString().trim() : "";
            String truId = etTruId.getText() != null ? etTruId.getText().toString().trim() : "";
            String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
            String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";
            String course = actvCourse.getText() != null ? actvCourse.getText().toString().trim() : "";
            String year = actvYear.getText() != null ? actvYear.getText().toString().trim() : "";

            if (name.isEmpty()) {
                etName.setError("Name is required");
                etName.requestFocus();
                return;
            }
            if (truId.isEmpty()) {
                etTruId.setError("TRU ID is required");
                etTruId.requestFocus();
                return;
            }
            if (email.isEmpty()) {
                etEmail.setError("Student email is required");
                etEmail.requestFocus();
                return;
            }
            if (password.isEmpty() || password.length() < 6) {
                etPassword.setError("Password must be at least 6 characters");
                etPassword.requestFocus();
                return;
            }
            if (course.isEmpty()) {
                actvCourse.setError("Please select your course/program");
                actvCourse.requestFocus();
                return;
            }
            if (year.isEmpty()) {
                actvYear.setError("Please select your year of study");
                actvYear.requestFocus();
                return;
            }

            List<String> selectedClubs = new ArrayList<>();
            for (int i = 0; i < chipGroupClubs.getChildCount(); i++) {
                android.view.View child = chipGroupClubs.getChildAt(i);
                if (child instanceof Chip) {
                    Chip chip = (Chip) child;
                    if (chip.isChecked()) {
                        selectedClubs.add(chip.getText().toString());
                    }
                }
            }

            String summary = "Account created for " + name + " (" + truId + ")\n" +
                    "Course: " + course + " (" + year + ")\n" +
                    "Clubs: " + (selectedClubs.isEmpty() ? "None" : String.join(", ", selectedClubs));

            Toast.makeText(this, "Sign Up Successful!\n" + summary, Toast.LENGTH_LONG).show();
        });
    }
}
