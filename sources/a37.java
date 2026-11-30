// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a37 {
    public final /* synthetic */ e a;
    public final /* synthetic */ f37 b;

    public a37(f37 f37Var, e eVar) {
        this.b = f37Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        f37 f37Var = this.b;
        v27 v27Var = f37Var.f;
        if (f37Var.getNeededLayoutManager() != f37Var.getCurrentLayoutManager() && f37Var.a()) {
            if (v27Var.N0 > 0) {
                f37Var.P = true;
                f37Var.o(false);
                return;
            }
            f37Var.b.setLayoutManager(f37Var.getNeededLayoutManager());
        }
        if (z && !f37Var.a()) {
            z = false;
        }
        f37Var.o((!z || v27Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        f37 f37Var = this.b;
        gb6 gb6Var = f37Var.L;
        if (f37Var.b.getLayoutManager() == f37Var.d || !f37Var.K) {
            return;
        }
        gl.r(gb6Var);
        gl.e3(gb6Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
