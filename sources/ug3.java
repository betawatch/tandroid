// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ug3 {
    public int a;
    public int b;
    public upb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static ug3 b(tg3 tg3Var, lf7 lf7Var) {
        ug3 ug3Var = new ug3();
        ug3Var.a = lf7Var.a;
        ug3Var.b = lf7Var.m;
        String str = lf7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        upb upbVar = new upb(spannableStringBuilder, 10.0f, gl.o());
        upbVar.q(tg3Var);
        ug3Var.c = upbVar;
        ug3Var.c.p(z77.A5(yw3.m(spannableStringBuilder, upbVar.a.getFontMetricsInt(), false, null, 0), lf7Var.c, ug3Var.c.a.getFontMetricsInt(), false));
        ug3Var.c.n(26);
        int M = gl.M(9.32f);
        upb upbVar2 = ug3Var.c;
        ug3Var.g = M + ((int) upbVar2.c);
        upbVar2.h();
        int[] iArr = etb.r8;
        int i = iArr[lf7Var.m % iArr.length];
        ug3Var.f = i;
        ug3Var.e = true;
        ug3Var.d = etb.w0(null, i, false);
        return ug3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = etb.w0(null, this.f, false);
        }
        etb.z0.setColor(etb.p1(etb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, this.g, gl.M(14.66f));
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), etb.z0);
        this.c.c(gl.M(4.66f), gl.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
