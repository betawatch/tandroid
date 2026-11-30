// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c47 {
    public final /* synthetic */ e a;
    public final /* synthetic */ h47 b;

    public c47(h47 h47Var, e eVar) {
        this.b = h47Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        h47 h47Var = this.b;
        x37 x37Var = h47Var.f;
        if (h47Var.getNeededLayoutManager() != h47Var.getCurrentLayoutManager() && h47Var.a()) {
            if (x37Var.N0 > 0) {
                h47Var.P = true;
                h47Var.o(false);
                return;
            }
            h47Var.b.setLayoutManager(h47Var.getNeededLayoutManager());
        }
        if (z && !h47Var.a()) {
            z = false;
        }
        h47Var.o((!z || x37Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        h47 h47Var = this.b;
        hb6 hb6Var = h47Var.L;
        if (h47Var.b.getLayoutManager() == h47Var.d || !h47Var.K) {
            return;
        }
        hl.r(hb6Var);
        hl.e3(hb6Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
