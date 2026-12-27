// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class u7f extends x7f {
    public final WindowInsets.Builder c;

    public u7f(h8f h8fVar) {
        super(h8fVar);
        WindowInsets g = h8fVar.g();
        this.c = g != null ? sx1.i(g) : sx1.h();
    }

    @Override // x7f
    public h8f b() {
        a();
        h8f h = h8f.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // x7f
    public void e(r26 r26Var) {
        this.c.setMandatorySystemGestureInsets(r26Var.d());
    }

    @Override // x7f
    public void f(r26 r26Var) {
        this.c.setStableInsets(r26Var.d());
    }

    @Override // x7f
    public void g(r26 r26Var) {
        this.c.setSystemGestureInsets(r26Var.d());
    }

    @Override // x7f
    public void h(r26 r26Var) {
        this.c.setSystemWindowInsets(r26Var.d());
    }

    @Override // x7f
    public void i(r26 r26Var) {
        this.c.setTappableElementInsets(r26Var.d());
    }

    public u7f() {
        this.c = sx1.h();
    }
}
