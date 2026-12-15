// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t19 implements d55, m45 {
    public final tm0 a;

    public t19(tm0 tm0Var) {
        this.a = tm0Var;
    }

    @Override // d55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        b().J(f, f2, f3, f4, canvas);
    }

    @Override // m45
    public final int a() {
        return ((m45) b()).a();
    }

    public final d55 b() {
        c55 f = l45.f();
        boolean z = f.a;
        tm0 tm0Var = this.a;
        return !z ? tm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? tm0Var.b : tm0Var.a;
    }

    @Override // m45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((m45) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // m45
    public final int e() {
        return ((m45) b()).e();
    }

    @Override // m45
    public final int f() {
        return ((m45) b()).f();
    }

    @Override // m45
    public final boolean g() {
        d55 b = b();
        return (b instanceof m45) && ((m45) b).g();
    }
}
