// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class r95 implements va5, ea5 {
    public final int a;
    public final /* synthetic */ s95 b;

    public r95(s95 s95Var, int i) {
        this.b = s95Var;
        this.a = i;
    }

    @Override // ea5
    public final int a() {
        boolean e = jl4.e(this.a);
        s95 s95Var = this.b;
        return e ? s95Var.s : s95Var.q;
    }

    @Override // ea5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // ea5
    public final int f() {
        boolean e = jl4.e(this.a);
        s95 s95Var = this.b;
        return e ? s95Var.n : s95Var.m;
    }

    @Override // ea5
    public final int g() {
        boolean e = jl4.e(this.a);
        s95 s95Var = this.b;
        return e ? s95Var.r : s95Var.p;
    }

    @Override // va5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }

    @Override // ea5
    public final boolean i() {
        return true;
    }
}
