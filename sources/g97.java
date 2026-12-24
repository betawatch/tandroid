// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class g97 {
    public final /* synthetic */ e a;
    public final /* synthetic */ l97 b;

    public g97(l97 l97Var, e eVar) {
        this.b = l97Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        l97 l97Var = this.b;
        b97 b97Var = l97Var.f;
        if (l97Var.getNeededLayoutManager() != l97Var.getCurrentLayoutManager() && l97Var.a()) {
            if (b97Var.N0 > 0) {
                l97Var.P = true;
                l97Var.o(false);
                return;
            }
            l97Var.b.setLayoutManager(l97Var.getNeededLayoutManager());
        }
        if (z && !l97Var.a()) {
            z = false;
        }
        l97Var.o((!z || b97Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        l97 l97Var = this.b;
        v86 v86Var = l97Var.L;
        if (l97Var.b.getLayoutManager() == l97Var.d || !l97Var.K) {
            return;
        }
        bm.r(v86Var);
        bm.h3(v86Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
