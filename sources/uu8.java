// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uu8 implements j05, tz4 {
    public final ll0 a;

    public uu8(ll0 ll0Var) {
        this.a = ll0Var;
    }

    @Override // tz4
    public final int a() {
        return ((tz4) b()).a();
    }

    public final j05 b() {
        i05 f = sz4.f();
        boolean z = f.a;
        ll0 ll0Var = this.a;
        return !z ? ll0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? ll0Var.b : ll0Var.a;
    }

    @Override // tz4
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((tz4) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // j05
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override // tz4
    public final int f() {
        return ((tz4) b()).f();
    }

    @Override // tz4
    public final int g() {
        return ((tz4) b()).g();
    }

    @Override // tz4
    public final boolean h() {
        j05 b = b();
        return (b instanceof tz4) && ((tz4) b).h();
    }
}
