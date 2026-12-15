// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ta9 extends MetricAffectingSpan implements LineHeightSpan {
    public ua9 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        ua9 ua9Var = this.a;
        if (ua9Var.b) {
            int i5 = ua9Var.f ? 7 : 2;
            if (i <= ua9Var.c) {
                fontMetricsInt.ascent -= bm.M((ua9Var.n ? 2 : 0) + i5);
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
        textPaint.setTextSize(bm.M(this.a.a ? 16.0f : hoa.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(this.a.a ? 16.0f : hoa.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
