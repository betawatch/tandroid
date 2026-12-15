// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class li3 {
    public int a;
    public int b;
    public xub c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static li3 b(ki3 ki3Var, ti7 ti7Var) {
        li3 li3Var = new li3();
        li3Var.a = ti7Var.a;
        li3Var.b = ti7Var.m;
        String str = ti7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        xub xubVar = new xub(spannableStringBuilder, 10.0f, bm.o());
        xubVar.q(ki3Var);
        li3Var.c = xubVar;
        li3Var.c.p(db7.E5(ry3.m(spannableStringBuilder, xubVar.a.getFontMetricsInt(), false, null, 0), ti7Var.c, li3Var.c.a.getFontMetricsInt(), false));
        li3Var.c.n(26);
        int M = bm.M(9.32f);
        xub xubVar2 = li3Var.c;
        li3Var.g = M + ((int) xubVar2.c);
        xubVar2.h();
        int[] iArr = gyb.l8;
        int i = iArr[ti7Var.m % iArr.length];
        li3Var.f = i;
        li3Var.e = true;
        li3Var.d = gyb.v0(null, i, false);
        return li3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = gyb.v0(null, this.f, false);
        }
        gyb.x0.setColor(gyb.p1(gyb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.g, bm.M(14.66f));
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), gyb.x0);
        this.c.c(bm.M(4.66f), bm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
