// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class se7 {
    public final /* synthetic */ e a;
    public final /* synthetic */ xe7 b;

    public se7(xe7 xe7Var, e eVar) {
        this.b = xe7Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        xe7 xe7Var = this.b;
        ne7 ne7Var = xe7Var.f;
        if (xe7Var.getNeededLayoutManager() != xe7Var.getCurrentLayoutManager() && xe7Var.a()) {
            if (ne7Var.Q0 > 0) {
                xe7Var.S = true;
                xe7Var.o(false);
                return;
            }
            xe7Var.b.setLayoutManager(xe7Var.getNeededLayoutManager());
        }
        if (z && !xe7Var.a()) {
            z = false;
        }
        xe7Var.o((!z || ne7Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        xe7 xe7Var = this.b;
        r17 r17Var = xe7Var.O;
        if (xe7Var.b.getLayoutManager() == xe7Var.d || !xe7Var.N) {
            return;
        }
        cn.r(r17Var);
        cn.h3(r17Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
