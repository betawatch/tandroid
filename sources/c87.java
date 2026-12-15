// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c87 {
    public final /* synthetic */ e a;
    public final /* synthetic */ h87 b;

    public c87(h87 h87Var, e eVar) {
        this.b = h87Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        h87 h87Var = this.b;
        x77 x77Var = h87Var.f;
        if (h87Var.getNeededLayoutManager() != h87Var.getCurrentLayoutManager() && h87Var.a()) {
            if (x77Var.N0 > 0) {
                h87Var.P = true;
                h87Var.o(false);
                return;
            }
            h87Var.b.setLayoutManager(h87Var.getNeededLayoutManager());
        }
        if (z && !h87Var.a()) {
            z = false;
        }
        h87Var.o((!z || x77Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        h87 h87Var = this.b;
        g86 g86Var = h87Var.L;
        if (h87Var.b.getLayoutManager() == h87Var.d || !h87Var.K) {
            return;
        }
        bm.r(g86Var);
        bm.g3(g86Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
