// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o89 implements t95, c95 {
    public final jn0 a;

    public o89(jn0 jn0Var) {
        this.a = jn0Var;
    }

    @Override // c95
    public final int a() {
        return ((c95) b()).a();
    }

    public final t95 b() {
        s95 f = b95.f();
        boolean z = f.a;
        jn0 jn0Var = this.a;
        return !z ? jn0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? jn0Var.b : jn0Var.a;
    }

    @Override // c95
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((c95) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // c95
    public final int e() {
        return ((c95) b()).e();
    }

    @Override // c95
    public final int f() {
        return ((c95) b()).f();
    }

    @Override // c95
    public final boolean g() {
        t95 b = b();
        return (b instanceof c95) && ((c95) b).g();
    }

    @Override // t95
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        b().t(f, f2, f3, f4, canvas);
    }
}
