// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t57 {
    public final /* synthetic */ e a;
    public final /* synthetic */ y57 b;

    public t57(y57 y57Var, e eVar) {
        this.b = y57Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        y57 y57Var = this.b;
        o57 o57Var = y57Var.f;
        if (y57Var.getNeededLayoutManager() != y57Var.getCurrentLayoutManager() && y57Var.a()) {
            if (o57Var.N0 > 0) {
                y57Var.P = true;
                y57Var.o(false);
                return;
            }
            y57Var.b.setLayoutManager(y57Var.getNeededLayoutManager());
        }
        if (z && !y57Var.a()) {
            z = false;
        }
        y57Var.o((!z || o57Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        y57 y57Var = this.b;
        pc6 pc6Var = y57Var.L;
        if (y57Var.b.getLayoutManager() == y57Var.d || !y57Var.K) {
            return;
        }
        ol.r(pc6Var);
        ol.e3(pc6Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
