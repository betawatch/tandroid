// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hu8 implements f25, o15 {
    public final bn0 a;

    public hu8(bn0 bn0Var) {
        this.a = bn0Var;
    }

    @Override // o15
    public final int a() {
        return ((o15) b()).a();
    }

    public final f25 b() {
        e25 f = n15.f();
        boolean z = f.a;
        bn0 bn0Var = this.a;
        return !z ? bn0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? bn0Var.b : bn0Var.a;
    }

    @Override // o15
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((o15) b()).e(f, f2, i, canvas, rectF);
    }

    @Override // f25
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        b().f(f, f2, f3, f4, canvas);
    }

    @Override // o15
    public final int g() {
        return ((o15) b()).g();
    }

    @Override // o15
    public final int h() {
        return ((o15) b()).h();
    }

    @Override // o15
    public final boolean i() {
        f25 b = b();
        return (b instanceof o15) && ((o15) b).i();
    }
}
