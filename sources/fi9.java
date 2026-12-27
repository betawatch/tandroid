// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fi9 extends MetricAffectingSpan implements LineHeightSpan {
    public gi9 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        gi9 gi9Var = this.a;
        if (gi9Var.b) {
            int i5 = gi9Var.f ? 7 : 2;
            if (i <= gi9Var.c) {
                fontMetricsInt.ascent -= an.M((gi9Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= an.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = an.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = an.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(an.M(this.a.a ? 16.0f : pwa.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(an.M(this.a.a ? 16.0f : pwa.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
