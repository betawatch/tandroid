// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class oq6 extends ReplacementSpan {
    public final String a;
    public final boolean b;
    public final TextPaint c;
    public final Paint d;
    public final float e;
    public final /* synthetic */ qq6 f;

    public oq6(qq6 qq6Var, int i, boolean z) {
        this.f = qq6Var;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.d = new Paint(1);
        String valueOf = String.valueOf(i);
        this.a = valueOf;
        this.b = z;
        textPaint.setTextSize(bm.O(11.0f));
        textPaint.setTypeface(bm.o());
        this.e = Math.max(bm.M(7.333f), textPaint.measureText(valueOf)) + bm.M(10.0f);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float M = f + bm.M(5.0f);
        float M2 = ((i3 + i5) / 2.0f) + bm.M(1.0f);
        float M3 = bm.M(17.333f) / 2.0f;
        int i6 = this.b ? p0c.xi : p0c.O9;
        qq6 qq6Var = this.f;
        int themedColor = qq6Var.getThemedColor(i6);
        Paint paint2 = this.d;
        paint2.setColor(themedColor);
        int themedColor2 = qq6Var.getThemedColor(p0c.m8);
        TextPaint textPaint = this.c;
        textPaint.setColor(themedColor2);
        RectF rectF = bm.P;
        float f2 = this.e;
        rectF.set(M, M2 - M3, M + f2, M2 + M3);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float A = xu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, M2);
        String str = this.a;
        canvas.drawText(str, ((f2 - textPaint.measureText(str)) / 2.0f) + M, A, textPaint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) Math.ceil(bm.M(5.0f) + this.e);
    }
}
