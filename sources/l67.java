// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l67 {
    public final /* synthetic */ e a;
    public final /* synthetic */ q67 b;

    public l67(q67 q67Var, e eVar) {
        this.b = q67Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        q67 q67Var = this.b;
        g67 g67Var = q67Var.f;
        if (q67Var.getNeededLayoutManager() != q67Var.getCurrentLayoutManager() && q67Var.a()) {
            if (g67Var.N0 > 0) {
                q67Var.P = true;
                q67Var.o(false);
                return;
            }
            q67Var.b.setLayoutManager(q67Var.getNeededLayoutManager());
        }
        if (z && !q67Var.a()) {
            z = false;
        }
        q67Var.o((!z || g67Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        q67 q67Var = this.b;
        pa6 pa6Var = q67Var.L;
        if (q67Var.b.getLayoutManager() == q67Var.d || !q67Var.K) {
            return;
        }
        ul.r(pa6Var);
        ul.f3(pa6Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
