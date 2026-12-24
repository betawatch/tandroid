// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ji3 {
    public int a;
    public int b;
    public dxb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static ji3 b(ii3 ii3Var, vj7 vj7Var) {
        ji3 ji3Var = new ji3();
        ji3Var.a = vj7Var.a;
        ji3Var.b = vj7Var.m;
        String str = vj7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        dxb dxbVar = new dxb(spannableStringBuilder, 10.0f, bm.o());
        dxbVar.q(ii3Var);
        ji3Var.c = dxbVar;
        ji3Var.c.p(fc7.M5(sy3.m(spannableStringBuilder, dxbVar.a.getFontMetricsInt(), false, null, 0), vj7Var.c, ji3Var.c.a.getFontMetricsInt(), false));
        ji3Var.c.n(26);
        int M = bm.M(9.32f);
        dxb dxbVar2 = ji3Var.c;
        ji3Var.g = M + ((int) dxbVar2.c);
        dxbVar2.h();
        int[] iArr = p0c.l8;
        int i = iArr[vj7Var.m % iArr.length];
        ji3Var.f = i;
        ji3Var.e = true;
        ji3Var.d = p0c.v0(null, i, false);
        return ji3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = p0c.v0(null, this.f, false);
        }
        p0c.x0.setColor(p0c.p1(p0c.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.g, bm.M(14.66f));
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), p0c.x0);
        this.c.c(bm.M(4.66f), bm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
