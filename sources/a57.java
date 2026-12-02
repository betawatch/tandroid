// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class a57 {
    public final /* synthetic */ e a;
    public final /* synthetic */ f57 b;

    public a57(f57 f57Var, e eVar) {
        this.b = f57Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        f57 f57Var = this.b;
        v47 v47Var = f57Var.f;
        if (f57Var.getNeededLayoutManager() != f57Var.getCurrentLayoutManager() && f57Var.a()) {
            if (v47Var.N0 > 0) {
                f57Var.P = true;
                f57Var.o(false);
                return;
            }
            f57Var.b.setLayoutManager(f57Var.getNeededLayoutManager());
        }
        if (z && !f57Var.a()) {
            z = false;
        }
        f57Var.o((!z || v47Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        f57 f57Var = this.b;
        f96 f96Var = f57Var.L;
        if (f57Var.b.getLayoutManager() == f57Var.d || !f57Var.K) {
            return;
        }
        gl.r(f96Var);
        gl.e3(f96Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
