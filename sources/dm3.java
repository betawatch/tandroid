// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dm3 {
    public int a;
    public int b;
    public z4c c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static dm3 b(cm3 cm3Var, vp7 vp7Var) {
        dm3 dm3Var = new dm3();
        dm3Var.a = vp7Var.a;
        dm3Var.b = vp7Var.m;
        String str = vp7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        z4c z4cVar = new z4c(spannableStringBuilder, 10.0f, cn.o());
        z4cVar.q(cm3Var);
        dm3Var.c = z4cVar;
        dm3Var.c.p(fi7.O5(u24.m(spannableStringBuilder, z4cVar.a.getFontMetricsInt(), false, null, 0), vp7Var.c, dm3Var.c.a.getFontMetricsInt(), false));
        dm3Var.c.n(26);
        int M = cn.M(9.32f);
        z4c z4cVar2 = dm3Var.c;
        dm3Var.g = M + ((int) z4cVar2.c);
        z4cVar2.h();
        int[] iArr = l8c.l8;
        int i = iArr[vp7Var.m % iArr.length];
        dm3Var.f = i;
        dm3Var.e = true;
        dm3Var.d = l8c.v0(null, i, false);
        return dm3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = l8c.v0(null, this.f, false);
        }
        l8c.x0.setColor(l8c.q1(l8c.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, this.g, cn.M(14.66f));
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), l8c.x0);
        this.c.c(cn.M(4.66f), cn.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
