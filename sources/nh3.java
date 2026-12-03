// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nh3 {
    public int a;
    public int b;
    public mqb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static nh3 b(mh3 mh3Var, eg7 eg7Var) {
        nh3 nh3Var = new nh3();
        nh3Var.a = eg7Var.a;
        nh3Var.b = eg7Var.m;
        String str = eg7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        mqb mqbVar = new mqb(spannableStringBuilder, 10.0f, ol.o());
        mqbVar.q(mh3Var);
        nh3Var.c = mqbVar;
        nh3Var.c.p(s87.B5(sx3.m(spannableStringBuilder, mqbVar.a.getFontMetricsInt(), false, null, 0), eg7Var.c, nh3Var.c.a.getFontMetricsInt(), false));
        nh3Var.c.n(26);
        int M = ol.M(9.32f);
        mqb mqbVar2 = nh3Var.c;
        nh3Var.g = M + ((int) mqbVar2.c);
        mqbVar2.h();
        int[] iArr = wtb.r8;
        int i = iArr[eg7Var.m % iArr.length];
        nh3Var.f = i;
        nh3Var.e = true;
        nh3Var.d = wtb.w0(null, i, false);
        return nh3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = wtb.w0(null, this.f, false);
        }
        wtb.z0.setColor(wtb.p1(wtb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, this.g, ol.M(14.66f));
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), wtb.z0);
        this.c.c(ol.M(4.66f), ol.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
