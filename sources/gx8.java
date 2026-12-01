// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gx8 implements c25, l15 {
    public final wl0 a;

    public gx8(wl0 wl0Var) {
        this.a = wl0Var;
    }

    @Override // l15
    public final int a() {
        return ((l15) b()).a();
    }

    public final c25 b() {
        b25 f = k15.f();
        boolean z = f.a;
        wl0 wl0Var = this.a;
        return !z ? wl0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? wl0Var.b : wl0Var.a;
    }

    @Override // l15
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((l15) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // c25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override // l15
    public final int f() {
        return ((l15) b()).f();
    }

    @Override // l15
    public final int g() {
        return ((l15) b()).g();
    }

    @Override // l15
    public final boolean h() {
        c25 b = b();
        return (b instanceof l15) && ((l15) b).h();
    }
}
