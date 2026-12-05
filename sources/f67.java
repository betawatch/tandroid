// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f67 {
    public final /* synthetic */ e a;
    public final /* synthetic */ k67 b;

    public f67(k67 k67Var, e eVar) {
        this.b = k67Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        k67 k67Var = this.b;
        a67 a67Var = k67Var.f;
        if (k67Var.getNeededLayoutManager() != k67Var.getCurrentLayoutManager() && k67Var.a()) {
            if (a67Var.N0 > 0) {
                k67Var.P = true;
                k67Var.o(false);
                return;
            }
            k67Var.b.setLayoutManager(k67Var.getNeededLayoutManager());
        }
        if (z && !k67Var.a()) {
            z = false;
        }
        k67Var.o((!z || a67Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        k67 k67Var = this.b;
        ka6 ka6Var = k67Var.L;
        if (k67Var.b.getLayoutManager() == k67Var.d || !k67Var.K) {
            return;
        }
        pl.r(ka6Var);
        pl.f3(ka6Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
