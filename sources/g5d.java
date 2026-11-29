// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class g5d extends j5d {
    public final WindowInsets.Builder c;

    public g5d(t5d t5dVar) {
        super(t5dVar);
        WindowInsets g = t5dVar.g();
        this.c = g != null ? vl1.i(g) : vl1.h();
    }

    @Override // j5d
    public t5d b() {
        a();
        t5d h = t5d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // j5d
    public void d(gs5 gs5Var) {
        this.c.setMandatorySystemGestureInsets(gs5Var.d());
    }

    @Override // j5d
    public void e(gs5 gs5Var) {
        this.c.setStableInsets(gs5Var.d());
    }

    @Override // j5d
    public void f(gs5 gs5Var) {
        this.c.setSystemGestureInsets(gs5Var.d());
    }

    @Override // j5d
    public void g(gs5 gs5Var) {
        this.c.setSystemWindowInsets(gs5Var.d());
    }

    @Override // j5d
    public void h(gs5 gs5Var) {
        this.c.setTappableElementInsets(gs5Var.d());
    }

    public g5d() {
        this.c = vl1.h();
    }
}
