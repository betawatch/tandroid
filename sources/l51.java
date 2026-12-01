// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l51 extends ReplacementSpan {
    public final atb a;
    public final Paint b = new Paint(1);
    public final upb c;
    public final Runnable d;
    public h51 e;
    public Integer f;

    public l51(String str, Runnable runnable, atb atbVar) {
        this.a = atbVar;
        this.d = runnable;
        this.c = new upb(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, atb atbVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        l51 l51Var = new l51(str, runnable, atbVar);
        spannableString.setSpan(l51Var, 0, spannableString.length(), 33);
        l51Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + gl.M(14.0f));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float O = gl.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        RectF rectF = gl.P;
        float f3 = O / 2.0f;
        rectF.set(f, f2 - f3, a() + f, f2 + f3);
        h51 h51Var = this.e;
        float a = h51Var == null ? 1.0f : h51Var.a(0.025f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        int intValue = num != null ? num.intValue() : etb.v0(etb.Fi, this.a);
        int p1 = etb.p1(0.15f, intValue);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        this.c.c(f + gl.M(7.0f), f2, 1.0f, intValue, canvas);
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
