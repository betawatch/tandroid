// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u19 implements e55, n45 {
    public final tm0 a;

    public u19(tm0 tm0Var) {
        this.a = tm0Var;
    }

    @Override // e55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        b().J(f, f2, f3, f4, canvas);
    }

    @Override // n45
    public final int a() {
        return ((n45) b()).a();
    }

    public final e55 b() {
        d55 f = m45.f();
        boolean z = f.a;
        tm0 tm0Var = this.a;
        return !z ? tm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? tm0Var.b : tm0Var.a;
    }

    @Override // n45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((n45) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // n45
    public final int e() {
        return ((n45) b()).e();
    }

    @Override // n45
    public final int f() {
        return ((n45) b()).f();
    }

    @Override // n45
    public final boolean g() {
        e55 b = b();
        return (b instanceof n45) && ((n45) b).g();
    }
}
