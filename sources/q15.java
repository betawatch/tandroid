// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class q15 implements v25, e25 {
    public final int a;
    public final /* synthetic */ r15 b;

    public q15(r15 r15Var, int i) {
        this.b = r15Var;
        this.a = i;
    }

    @Override // e25
    public final int a() {
        boolean c = ig4.c(this.a);
        r15 r15Var = this.b;
        return c ? r15Var.s : r15Var.q;
    }

    @Override // e25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // v25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // e25
    public final int f() {
        boolean c = ig4.c(this.a);
        r15 r15Var = this.b;
        return c ? r15Var.n : r15Var.m;
    }

    @Override // e25
    public final int g() {
        boolean c = ig4.c(this.a);
        r15 r15Var = this.b;
        return c ? r15Var.r : r15Var.p;
    }

    @Override // e25
    public final boolean h() {
        return true;
    }
}
