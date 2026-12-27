// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class s95 implements wa5, fa5 {
    public final int a;
    public final /* synthetic */ t95 b;

    public s95(t95 t95Var, int i) {
        this.b = t95Var;
        this.a = i;
    }

    @Override // fa5
    public final int a() {
        boolean e = kl4.e(this.a);
        t95 t95Var = this.b;
        return e ? t95Var.s : t95Var.q;
    }

    @Override // fa5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // fa5
    public final int f() {
        boolean e = kl4.e(this.a);
        t95 t95Var = this.b;
        return e ? t95Var.n : t95Var.m;
    }

    @Override // fa5
    public final int g() {
        boolean e = kl4.e(this.a);
        t95 t95Var = this.b;
        return e ? t95Var.r : t95Var.p;
    }

    @Override // wa5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }

    @Override // fa5
    public final boolean i() {
        return true;
    }
}
