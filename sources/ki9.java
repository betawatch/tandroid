// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ki9 extends MetricAffectingSpan implements LineHeightSpan {
    public li9 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        li9 li9Var = this.a;
        if (li9Var.b) {
            int i5 = li9Var.f ? 7 : 2;
            if (i <= li9Var.c) {
                fontMetricsInt.ascent -= cn.M((li9Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= cn.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = cn.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = cn.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(cn.M(this.a.a ? 16.0f : xwa.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(cn.M(this.a.a ? 16.0f : xwa.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
