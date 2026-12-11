// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d77 {
    public final /* synthetic */ e a;
    public final /* synthetic */ i77 b;

    public d77(i77 i77Var, e eVar) {
        this.b = i77Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        i77 i77Var = this.b;
        y67 y67Var = i77Var.f;
        if (i77Var.getNeededLayoutManager() != i77Var.getCurrentLayoutManager() && i77Var.a()) {
            if (y67Var.N0 > 0) {
                i77Var.P = true;
                i77Var.o(false);
                return;
            }
            i77Var.b.setLayoutManager(i77Var.getNeededLayoutManager());
        }
        if (z && !i77Var.a()) {
            z = false;
        }
        i77Var.o((!z || y67Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        i77 i77Var = this.b;
        s76 s76Var = i77Var.L;
        if (i77Var.b.getLayoutManager() == i77Var.d || !i77Var.K) {
            return;
        }
        am.r(s76Var);
        am.g3(s76Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
