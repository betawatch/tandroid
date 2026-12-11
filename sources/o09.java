// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o09 implements q45, z35 {
    public final tm0 a;

    public o09(tm0 tm0Var) {
        this.a = tm0Var;
    }

    @Override // q45
    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        b().P(f, f2, f3, f4, canvas);
    }

    @Override // z35
    public final int a() {
        return ((z35) b()).a();
    }

    public final q45 b() {
        p45 f = y35.f();
        boolean z = f.a;
        tm0 tm0Var = this.a;
        return !z ? tm0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? tm0Var.b : tm0Var.a;
    }

    @Override // z35
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((z35) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // z35
    public final int e() {
        return ((z35) b()).e();
    }

    @Override // z35
    public final int f() {
        return ((z35) b()).f();
    }

    @Override // z35
    public final boolean g() {
        q45 b = b();
        return (b instanceof z35) && ((z35) b).g();
    }
}
