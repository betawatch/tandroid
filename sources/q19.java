// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class q19 implements b55, k45 {
    public final tm0 a;

    public q19(tm0 tm0Var) {
        this.a = tm0Var;
    }

    @Override // b55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        b().J(f, f2, f3, f4, canvas);
    }

    @Override // k45
    public final int a() {
        return ((k45) b()).a();
    }

    public final b55 b() {
        a55 f = j45.f();
        boolean z = f.a;
        tm0 tm0Var = this.a;
        return !z ? tm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? tm0Var.b : tm0Var.a;
    }

    @Override // k45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((k45) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // k45
    public final int e() {
        return ((k45) b()).e();
    }

    @Override // k45
    public final int f() {
        return ((k45) b()).f();
    }

    @Override // k45
    public final boolean g() {
        b55 b = b();
        return (b instanceof k45) && ((k45) b).g();
    }
}
