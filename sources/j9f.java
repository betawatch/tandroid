// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class j9f extends m9f {
    public final WindowInsets.Builder c;

    public j9f(w9f w9fVar) {
        super(w9fVar);
        WindowInsets g = w9fVar.g();
        this.c = g != null ? tx1.i(g) : tx1.h();
    }

    @Override // m9f
    public w9f b() {
        a();
        w9f h = w9f.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // m9f
    public void e(t26 t26Var) {
        this.c.setMandatorySystemGestureInsets(t26Var.d());
    }

    @Override // m9f
    public void f(t26 t26Var) {
        this.c.setStableInsets(t26Var.d());
    }

    @Override // m9f
    public void g(t26 t26Var) {
        this.c.setSystemGestureInsets(t26Var.d());
    }

    @Override // m9f
    public void h(t26 t26Var) {
        this.c.setSystemWindowInsets(t26Var.d());
    }

    @Override // m9f
    public void i(t26 t26Var) {
        this.c.setTappableElementInsets(t26Var.d());
    }

    public j9f() {
        this.c = tx1.h();
    }
}
