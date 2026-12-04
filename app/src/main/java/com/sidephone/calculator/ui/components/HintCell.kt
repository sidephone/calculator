package com.sidephone.calculator.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import com.sidephone.calculator.ui.theme.DISABLED_ALPHA
import com.sidephone.calculator.ui.theme.Dimens

data class Hint(
	val functionLabelResId: Int = 0,
	val functionLabelIsLarge: Boolean = false,
	val primaryStyle: Boolean = false,
	val secondaryStyle: Boolean = false,
	val onClick: (() -> Unit)? = null
)


/**
 * One cell contains one function label. `hint == null` renders an
 * empty placeholder, so a grid keeps its shape even where a key has no hint.
 */
@Composable
fun HintCell(modifier: Modifier = Modifier, hint: Hint? = null) {
	val background = if (hint?.primaryStyle == true) {
		MaterialTheme.colorScheme.primary
	} else if (hint?.secondaryStyle == true) {
		MaterialTheme.colorScheme.secondary
	} else if (hint?.functionLabelResId == 0) {
		MaterialTheme.colorScheme.tertiary.copy(alpha = DISABLED_ALPHA)
	} else {
		MaterialTheme.colorScheme.tertiary
	}

	val textColor = if (hint?.primaryStyle == true) {
		MaterialTheme.colorScheme.onPrimary
	} else if (hint?.secondaryStyle == true) {
		MaterialTheme.colorScheme.onSecondary
	} else {
		MaterialTheme.colorScheme.onTertiary
	}

	Box(
		modifier = modifier
			.then(
				if (hint != null) {
					Modifier.background(background, RoundedCornerShape(Dimens.hintCellBorderRadius))
				} else {
					Modifier
				}
			)
			.then(
				if (hint?.onClick != null) {
					Modifier
						.focusProperties { canFocus = false }
						.clickable(onClick = hint.onClick)
				} else {
					Modifier
				}
			),
		contentAlignment = Alignment.Center
	) {
		if (hint != null) HintCellFunction(hint, textColor)
	}
}
