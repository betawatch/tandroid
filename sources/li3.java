// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class li3 {
    public int a;
    public int b;
    public vub c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static li3 b(ki3 ki3Var, ri7 ri7Var) {
        li3 li3Var = new li3();
        li3Var.a = ri7Var.a;
        li3Var.b = ri7Var.m;
        String str = ri7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        vub vubVar = new vub(spannableStringBuilder, 10.0f, bm.o());
        vubVar.q(ki3Var);
        li3Var.c = vubVar;
        li3Var.c.p(bb7.E5(ry3.m(spannableStringBuilder, vubVar.a.getFontMetricsInt(), false, null, 0), ri7Var.c, li3Var.c.a.getFontMetricsInt(), false));
        li3Var.c.n(26);
        int M = bm.M(9.32f);
        vub vubVar2 = li3Var.c;
        li3Var.g = M + ((int) vubVar2.c);
        vubVar2.h();
        int[] iArr = eyb.l8;
        int i = iArr[ri7Var.m % iArr.length];
        li3Var.f = i;
        li3Var.e = true;
        li3Var.d = eyb.v0(null, i, false);
        return li3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = eyb.v0(null, this.f, false);
        }
        eyb.x0.setColor(eyb.p1(eyb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.g, bm.M(14.66f));
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), eyb.x0);
        this.c.c(bm.M(4.66f), bm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
