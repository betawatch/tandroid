// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b57 {
    public final /* synthetic */ e a;
    public final /* synthetic */ g57 b;

    public b57(g57 g57Var, e eVar) {
        this.b = g57Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        g57 g57Var = this.b;
        w47 w47Var = g57Var.f;
        if (g57Var.getNeededLayoutManager() != g57Var.getCurrentLayoutManager() && g57Var.a()) {
            if (w47Var.N0 > 0) {
                g57Var.P = true;
                g57Var.o(false);
                return;
            }
            g57Var.b.setLayoutManager(g57Var.getNeededLayoutManager());
        }
        if (z && !g57Var.a()) {
            z = false;
        }
        g57Var.o((!z || w47Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        g57 g57Var = this.b;
        ac6 ac6Var = g57Var.L;
        if (g57Var.b.getLayoutManager() == g57Var.d || !g57Var.K) {
            return;
        }
        gl.r(ac6Var);
        gl.e3(ac6Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
