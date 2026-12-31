// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class px8 implements b45, k35 {
    public final en0 a;

    public px8(en0 en0Var) {
        this.a = en0Var;
    }

    @Override // k35
    public final int a() {
        return ((k35) b()).a();
    }

    public final b45 b() {
        a45 f = j35.f();
        boolean z = f.a;
        en0 en0Var = this.a;
        return !z ? en0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? en0Var.b : en0Var.a;
    }

    @Override // k35
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((k35) b()).e(f, f2, i, canvas, rectF);
    }

    @Override // b45
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        b().f(f, f2, f3, f4, canvas);
    }

    @Override // k35
    public final int g() {
        return ((k35) b()).g();
    }

    @Override // k35
    public final int h() {
        return ((k35) b()).h();
    }

    @Override // k35
    public final boolean i() {
        b45 b = b();
        return (b instanceof k35) && ((k35) b).i();
    }
}
