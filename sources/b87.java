// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b87 {
    public final /* synthetic */ e a;
    public final /* synthetic */ g87 b;

    public b87(g87 g87Var, e eVar) {
        this.b = g87Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        g87 g87Var = this.b;
        w77 w77Var = g87Var.f;
        if (g87Var.getNeededLayoutManager() != g87Var.getCurrentLayoutManager() && g87Var.a()) {
            if (w77Var.N0 > 0) {
                g87Var.P = true;
                g87Var.o(false);
                return;
            }
            g87Var.b.setLayoutManager(g87Var.getNeededLayoutManager());
        }
        if (z && !g87Var.a()) {
            z = false;
        }
        g87Var.o((!z || w77Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        g87 g87Var = this.b;
        f86 f86Var = g87Var.L;
        if (g87Var.b.getLayoutManager() == g87Var.d || !g87Var.K) {
            return;
        }
        bm.r(f86Var);
        bm.g3(f86Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
