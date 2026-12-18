// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qh9 extends MetricAffectingSpan implements LineHeightSpan {
    public rh9 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        rh9 rh9Var = this.a;
        if (rh9Var.b) {
            int i5 = rh9Var.f ? 7 : 2;
            if (i <= rh9Var.c) {
                fontMetricsInt.ascent -= cm.M((rh9Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= cm.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = cm.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = cm.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(cm.M(this.a.a ? 16.0f : hwa.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(cm.M(this.a.a ? 16.0f : hwa.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
