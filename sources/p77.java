// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p77 {
    public final /* synthetic */ e a;
    public final /* synthetic */ u77 b;

    public p77(u77 u77Var, e eVar) {
        this.b = u77Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        u77 u77Var = this.b;
        k77 k77Var = u77Var.f;
        if (u77Var.getNeededLayoutManager() != u77Var.getCurrentLayoutManager() && u77Var.a()) {
            if (k77Var.N0 > 0) {
                u77Var.P = true;
                u77Var.o(false);
                return;
            }
            u77Var.b.setLayoutManager(u77Var.getNeededLayoutManager());
        }
        if (z && !u77Var.a()) {
            z = false;
        }
        u77Var.o((!z || k77Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        u77 u77Var = this.b;
        l66 l66Var = u77Var.L;
        if (u77Var.b.getLayoutManager() == u77Var.d || !u77Var.K) {
            return;
        }
        bm.r(l66Var);
        bm.g3(l66Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
