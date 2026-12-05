// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nh3 {
    public int a;
    public int b;
    public asb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static nh3 b(mh3 mh3Var, qg7 qg7Var) {
        nh3 nh3Var = new nh3();
        nh3Var.a = qg7Var.a;
        nh3Var.b = qg7Var.m;
        String str = qg7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        asb asbVar = new asb(spannableStringBuilder, 10.0f, pl.o());
        asbVar.q(mh3Var);
        nh3Var.c = asbVar;
        nh3Var.c.p(e97.C5(ux3.m(spannableStringBuilder, asbVar.a.getFontMetricsInt(), false, null, 0), qg7Var.c, nh3Var.c.a.getFontMetricsInt(), false));
        nh3Var.c.n(26);
        int M = pl.M(9.32f);
        asb asbVar2 = nh3Var.c;
        nh3Var.g = M + ((int) asbVar2.c);
        asbVar2.h();
        int[] iArr = lvb.r8;
        int i = iArr[qg7Var.m % iArr.length];
        nh3Var.f = i;
        nh3Var.e = true;
        nh3Var.d = lvb.w0(null, i, false);
        return nh3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = lvb.w0(null, this.f, false);
        }
        lvb.z0.setColor(lvb.p1(lvb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, this.g, pl.M(14.66f));
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), lvb.z0);
        this.c.c(pl.M(4.66f), pl.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
