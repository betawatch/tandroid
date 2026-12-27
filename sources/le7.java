// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class le7 {
    public final /* synthetic */ e a;
    public final /* synthetic */ pe7 b;

    public le7(pe7 pe7Var, e eVar) {
        this.b = pe7Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        pe7 pe7Var = this.b;
        ge7 ge7Var = pe7Var.f;
        if (pe7Var.getNeededLayoutManager() != pe7Var.getCurrentLayoutManager() && pe7Var.a()) {
            if (ge7Var.Q0 > 0) {
                pe7Var.S = true;
                pe7Var.o(false);
                return;
            }
            pe7Var.b.setLayoutManager(pe7Var.getNeededLayoutManager());
        }
        if (z && !pe7Var.a()) {
            z = false;
        }
        pe7Var.o((!z || ge7Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        pe7 pe7Var = this.b;
        o47 o47Var = pe7Var.O;
        if (pe7Var.b.getLayoutManager() == pe7Var.d || !pe7Var.N) {
            return;
        }
        an.r(o47Var);
        an.i3(o47Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
