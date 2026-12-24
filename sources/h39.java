// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class h39 implements p55, y45 {
    public final sm0 a;

    public h39(sm0 sm0Var) {
        this.a = sm0Var;
    }

    @Override // y45
    public final int a() {
        return ((y45) b()).a();
    }

    public final p55 b() {
        o55 f = x45.f();
        boolean z = f.a;
        sm0 sm0Var = this.a;
        return !z ? sm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? sm0Var.b : sm0Var.a;
    }

    @Override // y45
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((y45) b()).e(f, f2, i, canvas, rectF);
    }

    @Override // p55
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        b().f(f, f2, f3, f4, canvas);
    }

    @Override // y45
    public final int g() {
        return ((y45) b()).g();
    }

    @Override // y45
    public final int h() {
        return ((y45) b()).h();
    }

    @Override // y45
    public final boolean i() {
        p55 b = b();
        return (b instanceof y45) && ((y45) b).i();
    }
}
