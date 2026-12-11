package com.careloop.backend.intake.dto;

import com.careloop.backend.intake.model.BriefDecision;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BriefLineDecisionRequest {
    @NotNull(message = "Decision is required (ACCEPTED, EDITED, REJECTED)")
    private BriefDecision decision;

    @Size(max = 2000, message = "Edited content must not exceed 2000 characters.")
    private String editedContent;
}
