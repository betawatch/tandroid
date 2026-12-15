// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class a45 implements e55, n45 {
    public final int a;
    public final /* synthetic */ b45 b;

    public a45(b45 b45Var, int i) {
        this.b = b45Var;
        this.a = i;
    }

    @Override // e55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // n45
    public final int a() {
        boolean c = jo4.c(this.a);
        b45 b45Var = this.b;
        return c ? b45Var.s : b45Var.q;
    }

    @Override // n45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // n45
    public final int e() {
        boolean c = jo4.c(this.a);
        b45 b45Var = this.b;
        return c ? b45Var.n : b45Var.m;
    }

    @Override // n45
    public final int f() {
        boolean c = jo4.c(this.a);
        b45 b45Var = this.b;
        return c ? b45Var.r : b45Var.p;
    }

    @Override // n45
    public final boolean g() {
        return true;
    }
}
