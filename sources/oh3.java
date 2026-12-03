// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oh3 {
    public int a;
    public int b;
    public nqb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static oh3 b(nh3 nh3Var, gg7 gg7Var) {
        oh3 oh3Var = new oh3();
        oh3Var.a = gg7Var.a;
        oh3Var.b = gg7Var.m;
        String str = gg7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        nqb nqbVar = new nqb(spannableStringBuilder, 10.0f, pl.o());
        nqbVar.q(nh3Var);
        oh3Var.c = nqbVar;
        oh3Var.c.p(u87.C5(tx3.m(spannableStringBuilder, nqbVar.a.getFontMetricsInt(), false, null, 0), gg7Var.c, oh3Var.c.a.getFontMetricsInt(), false));
        oh3Var.c.n(26);
        int M = pl.M(9.32f);
        nqb nqbVar2 = oh3Var.c;
        oh3Var.g = M + ((int) nqbVar2.c);
        nqbVar2.h();
        int[] iArr = wtb.r8;
        int i = iArr[gg7Var.m % iArr.length];
        oh3Var.f = i;
        oh3Var.e = true;
        oh3Var.d = wtb.w0(null, i, false);
        return oh3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = wtb.w0(null, this.f, false);
        }
        wtb.z0.setColor(wtb.p1(wtb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, this.g, pl.M(14.66f));
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), wtb.z0);
        this.c.c(pl.M(4.66f), pl.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
