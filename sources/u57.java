// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class u57 {
    public final /* synthetic */ e a;
    public final /* synthetic */ z57 b;

    public u57(z57 z57Var, e eVar) {
        this.b = z57Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        z57 z57Var = this.b;
        p57 p57Var = z57Var.f;
        if (z57Var.getNeededLayoutManager() != z57Var.getCurrentLayoutManager() && z57Var.a()) {
            if (p57Var.N0 > 0) {
                z57Var.P = true;
                z57Var.o(false);
                return;
            }
            z57Var.b.setLayoutManager(z57Var.getNeededLayoutManager());
        }
        if (z && !z57Var.a()) {
            z = false;
        }
        z57Var.o((!z || p57Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        z57 z57Var = this.b;
        qc6 qc6Var = z57Var.L;
        if (z57Var.b.getLayoutManager() == z57Var.d || !z57Var.K) {
            return;
        }
        ol.r(qc6Var);
        ol.e3(qc6Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
