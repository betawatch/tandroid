// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e59 extends MetricAffectingSpan implements LineHeightSpan {
    public f59 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        f59 f59Var = this.a;
        if (f59Var.b) {
            int i5 = f59Var.f ? 7 : 2;
            if (i <= f59Var.c) {
                fontMetricsInt.ascent -= hl.M((f59Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= hl.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = hl.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = hl.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(hl.M(this.a.a ? 16.0f : qia.S0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(hl.M(this.a.a ? 16.0f : qia.S0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
