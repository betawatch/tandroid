// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class r7d extends u7d {
    public final WindowInsets.Builder c;

    public r7d(e8d e8dVar) {
        super(e8dVar);
        WindowInsets g = e8dVar.g();
        this.c = g != null ? jl1.i(g) : jl1.h();
    }

    @Override // u7d
    public e8d b() {
        a();
        e8d h = e8d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // u7d
    public void d(lt5 lt5Var) {
        this.c.setMandatorySystemGestureInsets(lt5Var.d());
    }

    @Override // u7d
    public void e(lt5 lt5Var) {
        this.c.setStableInsets(lt5Var.d());
    }

    @Override // u7d
    public void f(lt5 lt5Var) {
        this.c.setSystemGestureInsets(lt5Var.d());
    }

    @Override // u7d
    public void g(lt5 lt5Var) {
        this.c.setSystemWindowInsets(lt5Var.d());
    }

    @Override // u7d
    public void h(lt5 lt5Var) {
        this.c.setTappableElementInsets(lt5Var.d());
    }

    public r7d() {
        this.c = jl1.h();
    }
}
