// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class s7d extends v7d {
    public final WindowInsets.Builder c;

    public s7d(f8d f8dVar) {
        super(f8dVar);
        WindowInsets g = f8dVar.g();
        this.c = g != null ? jl1.i(g) : jl1.h();
    }

    @Override // v7d
    public f8d b() {
        a();
        f8d h = f8d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // v7d
    public void d(kt5 kt5Var) {
        this.c.setMandatorySystemGestureInsets(kt5Var.d());
    }

    @Override // v7d
    public void e(kt5 kt5Var) {
        this.c.setStableInsets(kt5Var.d());
    }

    @Override // v7d
    public void f(kt5 kt5Var) {
        this.c.setSystemGestureInsets(kt5Var.d());
    }

    @Override // v7d
    public void g(kt5 kt5Var) {
        this.c.setSystemWindowInsets(kt5Var.d());
    }

    @Override // v7d
    public void h(kt5 kt5Var) {
        this.c.setTappableElementInsets(kt5Var.d());
    }

    public s7d() {
        this.c = jl1.h();
    }
}
