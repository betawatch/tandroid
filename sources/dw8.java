// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dw8 implements e15, o05 {
    public final ll0 a;

    public dw8(ll0 ll0Var) {
        this.a = ll0Var;
    }

    @Override // o05
    public final int a() {
        return ((o05) b()).a();
    }

    public final e15 b() {
        d15 f = n05.f();
        boolean z = f.a;
        ll0 ll0Var = this.a;
        return !z ? ll0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? ll0Var.b : ll0Var.a;
    }

    @Override // o05
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((o05) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // e15
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override // o05
    public final int f() {
        return ((o05) b()).f();
    }

    @Override // o05
    public final int g() {
        return ((o05) b()).g();
    }

    @Override // o05
    public final boolean h() {
        e15 b = b();
        return (b instanceof o05) && ((o05) b).h();
    }
}
