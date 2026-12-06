// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class th3 {
    public int a;
    public int b;
    public hsb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static th3 b(sh3 sh3Var, wg7 wg7Var) {
        th3 th3Var = new th3();
        th3Var.a = wg7Var.a;
        th3Var.b = wg7Var.m;
        String str = wg7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        hsb hsbVar = new hsb(spannableStringBuilder, 10.0f, ul.o());
        hsbVar.q(sh3Var);
        th3Var.c = hsbVar;
        th3Var.c.p(k97.C5(yx3.m(spannableStringBuilder, hsbVar.a.getFontMetricsInt(), false, null, 0), wg7Var.c, th3Var.c.a.getFontMetricsInt(), false));
        th3Var.c.n(26);
        int M = ul.M(9.32f);
        hsb hsbVar2 = th3Var.c;
        th3Var.g = M + ((int) hsbVar2.c);
        hsbVar2.h();
        int[] iArr = svb.r8;
        int i = iArr[wg7Var.m % iArr.length];
        th3Var.f = i;
        th3Var.e = true;
        th3Var.d = svb.x0(null, i, false);
        return th3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = svb.x0(null, this.f, false);
        }
        svb.z0.setColor(svb.r1(svb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, this.g, ul.M(14.66f));
        canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), svb.z0);
        this.c.c(ul.M(4.66f), ul.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
