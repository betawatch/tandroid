// default package

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j89 extends MetricAffectingSpan implements LineHeightSpan {
    public k89 a;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        k89 k89Var = this.a;
        if (k89Var.b) {
            int i5 = k89Var.f ? 7 : 2;
            if (i <= k89Var.c) {
                fontMetricsInt.ascent -= pl.M((k89Var.n ? 2 : 0) + i5);
                fontMetricsInt.top -= pl.M((this.a.n ? 2 : 0) + i5);
            }
            if (i2 >= this.a.d) {
                float f = i5;
                fontMetricsInt.descent = pl.M(f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = pl.M(f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint == null) {
            return;
        }
        textPaint.setTextSize(pl.M(this.a.a ? 16.0f : tla.R0 - 2));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(pl.M(this.a.a ? 16.0f : tla.R0 - 2));
        textPaint.setTextScaleX(this.a.a ? 1.1f : 1.0f);
    }
}
