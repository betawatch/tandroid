// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class q55 implements u65, d65 {
    public final int a;
    public final /* synthetic */ r55 b;

    public q55(r55 r55Var, int i) {
        this.b = r55Var;
        this.a = i;
    }

    @Override // d65
    public final int a() {
        boolean e = rh4.e(this.a);
        r55 r55Var = this.b;
        return e ? r55Var.s : r55Var.q;
    }

    @Override // d65
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // d65
    public final int e() {
        boolean e = rh4.e(this.a);
        r55 r55Var = this.b;
        return e ? r55Var.n : r55Var.m;
    }

    @Override // d65
    public final int f() {
        boolean e = rh4.e(this.a);
        r55 r55Var = this.b;
        return e ? r55Var.r : r55Var.p;
    }

    @Override // d65
    public final boolean h() {
        return true;
    }

    @Override // u65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }
}
