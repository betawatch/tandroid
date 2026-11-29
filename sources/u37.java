// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u37 {
    public final /* synthetic */ e a;
    public final /* synthetic */ z37 b;

    public u37(z37 z37Var, e eVar) {
        this.b = z37Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        z37 z37Var = this.b;
        p37 p37Var = z37Var.f;
        if (z37Var.getNeededLayoutManager() != z37Var.getCurrentLayoutManager() && z37Var.a()) {
            if (p37Var.N0 > 0) {
                z37Var.P = true;
                z37Var.o(false);
                return;
            }
            z37Var.b.setLayoutManager(z37Var.getNeededLayoutManager());
        }
        if (z && !z37Var.a()) {
            z = false;
        }
        z37Var.o((!z || p37Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        z37 z37Var = this.b;
        z76 z76Var = z37Var.L;
        if (z37Var.b.getLayoutManager() == z37Var.d || !z37Var.K) {
            return;
        }
        hm.r(z76Var);
        hm.d3(z76Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
