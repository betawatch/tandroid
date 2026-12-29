// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s29 implements v65, e65 {
    public final kn0 a;

    public s29(kn0 kn0Var) {
        this.a = kn0Var;
    }

    @Override // e65
    public final int a() {
        return ((e65) b()).a();
    }

    public final v65 b() {
        u65 f = d65.f();
        boolean z = f.a;
        kn0 kn0Var = this.a;
        return !z ? kn0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? kn0Var.b : kn0Var.a;
    }

    @Override // e65
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((e65) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // e65
    public final int e() {
        return ((e65) b()).e();
    }

    @Override // e65
    public final int f() {
        return ((e65) b()).f();
    }

    @Override // e65
    public final boolean h() {
        v65 b = b();
        return (b instanceof e65) && ((e65) b).h();
    }

    @Override // v65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        b().n(f, f2, f3, f4, canvas);
    }
}
