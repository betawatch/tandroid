// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class a79 extends MetricAffectingSpan implements LineHeightSpan {
    public b79 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        b79 b79Var = this.a;
        if (b79Var.b) {
            int i5 = b79Var.f ? 7 : 2;
            if (i <= b79Var.c) {
                fontMetricsInt.ascent -= ol.M((b79Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= ol.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = ol.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = ol.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(ol.M(this.a.a ? 16.0f : mka.R0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(ol.M(this.a.a ? 16.0f : mka.R0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
