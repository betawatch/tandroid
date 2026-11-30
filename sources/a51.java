// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a51 extends ReplacementSpan {
    public final trb a;
    public final Paint b = new Paint(1);
    public final mob c;
    public final Runnable d;
    public w41 e;
    public Integer f;

    public a51(String str, Runnable runnable, trb trbVar) {
        this.a = trbVar;
        this.d = runnable;
        this.c = new mob(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, trb trbVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        a51 a51Var = new a51(str, runnable, trbVar);
        spannableString.setSpan(a51Var, 0, spannableString.length(), 33);
        a51Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + hl.M(14.0f));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float O = hl.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        RectF rectF = hl.P;
        float f3 = O / 2.0f;
        rectF.set(f, f2 - f3, a() + f, f2 + f3);
        w41 w41Var = this.e;
        float a = w41Var == null ? 1.0f : w41Var.a(0.025f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        int intValue = num != null ? num.intValue() : xrb.v0(xrb.Fi, this.a);
        int p1 = xrb.p1(0.15f, intValue);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        this.c.c(f + hl.M(7.0f), f2, 1.0f, intValue, canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return a();
    }
}
