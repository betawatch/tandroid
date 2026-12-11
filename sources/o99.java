// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o99 extends MetricAffectingSpan implements LineHeightSpan {
    public p99 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        p99 p99Var = this.a;
        if (p99Var.b) {
            int i5 = p99Var.f ? 7 : 2;
            if (i <= p99Var.c) {
                fontMetricsInt.ascent -= am.M((p99Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= am.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = am.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = am.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(am.M(this.a.a ? 16.0f : uma.R0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(am.M(this.a.a ? 16.0f : uma.R0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
