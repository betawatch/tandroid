// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class s15 implements x25, g25 {
    public final int a;
    public final /* synthetic */ t15 b;

    public s15(t15 t15Var, int i) {
        this.b = t15Var;
        this.a = i;
    }

    @Override // g25
    public final int a() {
        boolean c = en4.c(this.a);
        t15 t15Var = this.b;
        return c ? t15Var.s : t15Var.q;
    }

    @Override // g25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // x25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // g25
    public final int f() {
        boolean c = en4.c(this.a);
        t15 t15Var = this.b;
        return c ? t15Var.n : t15Var.m;
    }

    @Override // g25
    public final int g() {
        boolean c = en4.c(this.a);
        t15 t15Var = this.b;
        return c ? t15Var.r : t15Var.p;
    }

    @Override // g25
    public final boolean h() {
        return true;
    }
}
