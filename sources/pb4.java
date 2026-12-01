// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pb4 extends MetricAffectingSpan implements LeadingMarginSpan, LineHeightSpan {
    public final ml2 a;
    public final boolean b;
    public final boolean c;
    public final x77 d;

    public pb4(ml2 ml2Var, boolean z, boolean z2, boolean z3, TextPaint textPaint) {
        x77 x77Var = new x77();
        this.d = x77Var;
        this.a = ml2Var;
        this.b = z;
        this.c = z2;
        x77Var.p(ml2Var.a, z3);
        TextPaint textPaint2 = new TextPaint(textPaint);
        a(textPaint2);
        x77Var.e = StaticLayout.Builder.obtain("M", 0, 1, textPaint2, gl.M(100.0f)).setIncludePad(false).build();
    }

    public final void a(TextPaint textPaint) {
        textPaint.setTextSize(gl.M(vja.S0 - this.a.c));
        textPaint.setTypeface(Typeface.MONOSPACE);
    }

    public final int b() {
        return gl.M(12.0f) + (this.c ? 0 : gl.M(8.0f));
    }

    public final int c() {
        return this.d.i() + (this.b ? 0 : gl.M(8.0f));
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (i <= spanned.getSpanStart(this)) {
                fontMetricsInt.ascent -= c();
                fontMetricsInt.top -= c();
            }
            if (i2 >= spanned.getSpanEnd(this)) {
                fontMetricsInt.descent = b() + fontMetricsInt.descent;
                fontMetricsInt.bottom = b() + fontMetricsInt.bottom;
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return gl.M(14.0f);
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}
