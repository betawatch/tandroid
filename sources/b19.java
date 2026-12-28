// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b19 implements u65, d65 {
    public final kn0 a;

    public b19(kn0 kn0Var) {
        this.a = kn0Var;
    }

    @Override // d65
    public final int a() {
        return ((d65) b()).a();
    }

    public final u65 b() {
        t65 f = c65.f();
        boolean z = f.a;
        kn0 kn0Var = this.a;
        return !z ? kn0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? kn0Var.b : kn0Var.a;
    }

    @Override // d65
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((d65) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // d65
    public final int e() {
        return ((d65) b()).e();
    }

    @Override // d65
    public final int f() {
        return ((d65) b()).f();
    }

    @Override // d65
    public final boolean h() {
        u65 b = b();
        return (b instanceof d65) && ((d65) b).h();
    }

    @Override // u65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        b().n(f, f2, f3, f4, canvas);
    }
}
