// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ea9 extends MetricAffectingSpan implements LineHeightSpan {
    public fa9 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        fa9 fa9Var = this.a;
        if (fa9Var.b) {
            int i5 = fa9Var.f ? 7 : 2;
            if (i <= fa9Var.c) {
                fontMetricsInt.ascent -= nm.M((fa9Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= nm.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = nm.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = nm.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(nm.M(this.a.a ? 16.0f : fna.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(nm.M(this.a.a ? 16.0f : fna.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
