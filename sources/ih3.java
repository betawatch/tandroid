// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ih3 {
    public int a;
    public int b;
    public ore c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static ih3 b(hh3 hh3Var, mf7 mf7Var) {
        ih3 ih3Var = new ih3();
        ih3Var.a = mf7Var.a;
        ih3Var.b = mf7Var.m;
        String str = mf7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        ore oreVar = new ore(spannableStringBuilder, 10.0f, pm.o());
        oreVar.q(hh3Var);
        ih3Var.c = oreVar;
        ih3Var.c.p(z77.Q5(wx3.m(spannableStringBuilder, oreVar.a.getFontMetricsInt(), false, null, 0), mf7Var.c, ih3Var.c.a.getFontMetricsInt(), false));
        ih3Var.c.n(26);
        int M = pm.M(9.32f);
        ore oreVar2 = ih3Var.c;
        ih3Var.g = M + ((int) oreVar2.c);
        oreVar2.h();
        int[] iArr = ave.l8;
        int i = iArr[mf7Var.m % iArr.length];
        ih3Var.f = i;
        ih3Var.e = true;
        ih3Var.d = ave.v0(null, i, false);
        return ih3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = ave.v0(null, this.f, false);
        }
        ave.x0.setColor(ave.q1(ave.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, this.g, pm.M(14.66f));
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), ave.x0);
        this.c.c(pm.M(4.66f), pm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
