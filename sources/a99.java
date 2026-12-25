// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a99 implements ab5, ja5 {
    public final jo0 a;

    public a99(jo0 jo0Var) {
        this.a = jo0Var;
    }

    @Override // ja5
    public final int a() {
        return ((ja5) b()).a();
    }

    public final ab5 b() {
        za5 f = ia5.f();
        boolean z = f.a;
        jo0 jo0Var = this.a;
        return !z ? jo0Var.c : (!f.b || Build.VERSION.SDK_INT < 33) ? jo0Var.b : jo0Var.a;
    }

    @Override // ja5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((ja5) b()).d(f, f2, i, canvas, rectF);
    }

    @Override // ja5
    public final int e() {
        return ((ja5) b()).e();
    }

    @Override // ja5
    public final int g() {
        return ((ja5) b()).g();
    }

    @Override // ab5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        b().h(f, f2, f3, f4, canvas);
    }

    @Override // ja5
    public final boolean i() {
        ab5 b = b();
        return (b instanceof ja5) && ((ja5) b).i();
    }
}
