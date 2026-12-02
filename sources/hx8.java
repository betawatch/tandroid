// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class hx8 implements b25, k15 {
    public final wl0 a;

    public hx8(wl0 wl0Var) {
        this.a = wl0Var;
    }

    @Override // k15
    public final int a() {
        return ((k15) b()).a();
    }

    public final b25 b() {
        a25 f = j15.f();
        boolean z = f.a;
        wl0 wl0Var = this.a;
        return !z ? wl0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? wl0Var.b : wl0Var.a;
    }

    @Override // k15
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((k15) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // b25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override // k15
    public final int f() {
        return ((k15) b()).f();
    }

    @Override // k15
    public final int g() {
        return ((k15) b()).g();
    }

    @Override // k15
    public final boolean h() {
        b25 b = b();
        return (b instanceof k15) && ((k15) b).h();
    }
}
