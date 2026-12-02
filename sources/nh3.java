// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nh3 {
    public int a;
    public int b;
    public nqb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static nh3 b(mh3 mh3Var, fg7 fg7Var) {
        nh3 nh3Var = new nh3();
        nh3Var.a = fg7Var.a;
        nh3Var.b = fg7Var.m;
        String str = fg7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        nqb nqbVar = new nqb(spannableStringBuilder, 10.0f, ol.o());
        nqbVar.q(mh3Var);
        nh3Var.c = nqbVar;
        nh3Var.c.p(t87.B5(sx3.m(spannableStringBuilder, nqbVar.a.getFontMetricsInt(), false, null, 0), fg7Var.c, nh3Var.c.a.getFontMetricsInt(), false));
        nh3Var.c.n(26);
        int M = ol.M(9.32f);
        nqb nqbVar2 = nh3Var.c;
        nh3Var.g = M + ((int) nqbVar2.c);
        nqbVar2.h();
        int[] iArr = xtb.r8;
        int i = iArr[fg7Var.m % iArr.length];
        nh3Var.f = i;
        nh3Var.e = true;
        nh3Var.d = xtb.w0(null, i, false);
        return nh3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = xtb.w0(null, this.f, false);
        }
        xtb.z0.setColor(xtb.p1(xtb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, this.g, ol.M(14.66f));
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), xtb.z0);
        this.c.c(ol.M(4.66f), ol.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
