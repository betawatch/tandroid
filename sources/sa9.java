// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sa9 extends MetricAffectingSpan implements LineHeightSpan {
    public ta9 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        ta9 ta9Var = this.a;
        if (ta9Var.b) {
            int i5 = ta9Var.f ? 7 : 2;
            if (i <= ta9Var.c) {
                fontMetricsInt.ascent -= bm.M((ta9Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= bm.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = bm.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = bm.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(bm.M(this.a.a ? 16.0f : goa.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(this.a.a ? 16.0f : goa.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
