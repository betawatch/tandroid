// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class i69 extends MetricAffectingSpan implements LineHeightSpan {
    public j69 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        j69 j69Var = this.a;
        if (j69Var.b) {
            int i5 = j69Var.f ? 7 : 2;
            if (i <= j69Var.c) {
                fontMetricsInt.ascent -= gl.M((j69Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= gl.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = gl.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = gl.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(gl.M(this.a.a ? 16.0f : wja.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(gl.M(this.a.a ? 16.0f : wja.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
