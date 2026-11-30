// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bg3 {
    public int a;
    public int b;
    public mob c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static bg3 b(ag3 ag3Var, ke7 ke7Var) {
        bg3 bg3Var = new bg3();
        bg3Var.a = ke7Var.a;
        bg3Var.b = ke7Var.m;
        String str = ke7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        mob mobVar = new mob(spannableStringBuilder, 10.0f, hl.o());
        mobVar.q(ag3Var);
        bg3Var.c = mobVar;
        bg3Var.c.p(a77.A5(bw3.m(spannableStringBuilder, mobVar.a.getFontMetricsInt(), false, null, 0), ke7Var.c, bg3Var.c.a.getFontMetricsInt(), false));
        bg3Var.c.n(26);
        int M = hl.M(9.32f);
        mob mobVar2 = bg3Var.c;
        bg3Var.g = M + ((int) mobVar2.c);
        mobVar2.h();
        int[] iArr = xrb.r8;
        int i = iArr[ke7Var.m % iArr.length];
        bg3Var.f = i;
        bg3Var.e = true;
        bg3Var.d = xrb.w0(null, i, false);
        return bg3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = xrb.w0(null, this.f, false);
        }
        xrb.z0.setColor(xrb.p1(xrb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, this.g, hl.M(14.66f));
        canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), xrb.z0);
        this.c.c(hl.M(4.66f), hl.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
