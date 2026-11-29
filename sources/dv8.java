// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dv8 implements f15, p05 {
    public final lm0 a;

    public dv8(lm0 lm0Var) {
        this.a = lm0Var;
    }

    @Override // p05
    public final int a() {
        return ((p05) b()).a();
    }

    public final f15 b() {
        e15 f = o05.f();
        boolean z = f.a;
        lm0 lm0Var = this.a;
        return !z ? lm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? lm0Var.b : lm0Var.a;
    }

    @Override // p05
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((p05) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // f15
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override // p05
    public final int f() {
        return ((p05) b()).f();
    }

    @Override // p05
    public final int g() {
        return ((p05) b()).g();
    }

    @Override // p05
    public final boolean h() {
        f15 b = b();
        return (b instanceof p05) && ((p05) b).h();
    }
}
