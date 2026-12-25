// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bm3 {
    public int a;
    public int b;
    public t3c c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static bm3 b(am3 am3Var, ip7 ip7Var) {
        bm3 bm3Var = new bm3();
        bm3Var.a = ip7Var.a;
        bm3Var.b = ip7Var.m;
        String str = ip7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        t3c t3cVar = new t3c(spannableStringBuilder, 10.0f, cn.o());
        t3cVar.q(am3Var);
        bm3Var.c = t3cVar;
        bm3Var.c.p(qh7.O5(s24.m(spannableStringBuilder, t3cVar.a.getFontMetricsInt(), false, null, 0), ip7Var.c, bm3Var.c.a.getFontMetricsInt(), false));
        bm3Var.c.n(26);
        int M = cn.M(9.32f);
        t3c t3cVar2 = bm3Var.c;
        bm3Var.g = M + ((int) t3cVar2.c);
        t3cVar2.h();
        int[] iArr = d7c.l8;
        int i = iArr[ip7Var.m % iArr.length];
        bm3Var.f = i;
        bm3Var.e = true;
        bm3Var.d = d7c.v0(null, i, false);
        return bm3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = d7c.v0(null, this.f, false);
        }
        d7c.x0.setColor(d7c.q1(d7c.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, this.g, cn.M(14.66f));
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), d7c.x0);
        this.c.c(cn.M(4.66f), cn.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
