// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ki3 {
    public int a;
    public int b;
    public mub c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static ki3 b(ji3 ji3Var, ni7 ni7Var) {
        ki3 ki3Var = new ki3();
        ki3Var.a = ni7Var.a;
        ki3Var.b = ni7Var.m;
        String str = ni7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        mub mubVar = new mub(spannableStringBuilder, 10.0f, bm.o());
        mubVar.q(ji3Var);
        ki3Var.c = mubVar;
        ki3Var.c.p(xa7.E5(oy3.m(spannableStringBuilder, mubVar.a.getFontMetricsInt(), false, null, 0), ni7Var.c, ki3Var.c.a.getFontMetricsInt(), false));
        ki3Var.c.n(26);
        int M = bm.M(9.32f);
        mub mubVar2 = ki3Var.c;
        ki3Var.g = M + ((int) mubVar2.c);
        mubVar2.h();
        int[] iArr = vxb.l8;
        int i = iArr[ni7Var.m % iArr.length];
        ki3Var.f = i;
        ki3Var.e = true;
        ki3Var.d = vxb.v0(null, i, false);
        return ki3Var;
    }

    public final void a(Canvas canvas) {
        if (this.e) {
            this.d = vxb.v0(null, this.f, false);
        }
        vxb.x0.setColor(vxb.p1(vxb.I.o() ? 0.2f : 0.1f, this.d));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.g, bm.M(14.66f));
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), vxb.x0);
        this.c.c(bm.M(4.66f), bm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
