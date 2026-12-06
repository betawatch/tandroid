// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s89 extends MetricAffectingSpan implements LineHeightSpan {
    public t89 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        t89 t89Var = this.a;
        if (t89Var.b) {
            int i5 = t89Var.f ? 7 : 2;
            if (i <= t89Var.c) {
                fontMetricsInt.ascent -= ul.M((t89Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= ul.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = ul.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = ul.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(ul.M(this.a.a ? 16.0f : fma.R0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(ul.M(this.a.a ? 16.0f : fma.R0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
