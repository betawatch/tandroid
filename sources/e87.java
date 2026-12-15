// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class e87 {
    public final /* synthetic */ e a;
    public final /* synthetic */ j87 b;

    public e87(j87 j87Var, e eVar) {
        this.b = j87Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        j87 j87Var = this.b;
        z77 z77Var = j87Var.f;
        if (j87Var.getNeededLayoutManager() != j87Var.getCurrentLayoutManager() && j87Var.a()) {
            if (z77Var.N0 > 0) {
                j87Var.P = true;
                j87Var.o(false);
                return;
            }
            j87Var.b.setLayoutManager(j87Var.getNeededLayoutManager());
        }
        if (z && !j87Var.a()) {
            z = false;
        }
        j87Var.o((!z || z77Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        j87 j87Var = this.b;
        g76 g76Var = j87Var.L;
        if (j87Var.b.getLayoutManager() == j87Var.d || !j87Var.K) {
            return;
        }
        bm.r(g76Var);
        bm.g3(g76Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
