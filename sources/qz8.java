// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qz8 implements l35, u25 {
    public final nm0 a;

    public qz8(nm0 nm0Var) {
        this.a = nm0Var;
    }

    @Override // l35
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        b().B(f, f2, f3, f4, canvas);
    }

    @Override // u25
    public final int a() {
        return ((u25) b()).a();
    }

    public final l35 b() {
        k35 f = t25.f();
        boolean z = f.a;
        nm0 nm0Var = this.a;
        return !z ? nm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? nm0Var.b : nm0Var.a;
    }

    @Override // u25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((u25) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // u25
    public final int e() {
        return ((u25) b()).e();
    }

    @Override // u25
    public final int f() {
        return ((u25) b()).f();
    }

    @Override // u25
    public final boolean g() {
        l35 b = b();
        return (b instanceof u25) && ((u25) b).g();
    }
}
