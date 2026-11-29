// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f49 extends MetricAffectingSpan implements LineHeightSpan {
    public g49 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        g49 g49Var = this.a;
        if (g49Var.b) {
            int i5 = g49Var.f ? 7 : 2;
            if (i <= g49Var.c) {
                fontMetricsInt.ascent -= hm.L((g49Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= hm.L((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = hm.L(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = hm.L(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(hm.L(this.a.a ? 16.0f : rha.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(hm.L(this.a.a ? 16.0f : rha.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
