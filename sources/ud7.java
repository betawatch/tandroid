// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ud7 {
    public final /* synthetic */ e a;
    public final /* synthetic */ zd7 b;

    public ud7(zd7 zd7Var, e eVar) {
        this.b = zd7Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        zd7 zd7Var = this.b;
        pd7 pd7Var = zd7Var.f;
        if (zd7Var.getNeededLayoutManager() != zd7Var.getCurrentLayoutManager() && zd7Var.a()) {
            if (pd7Var.Q0 > 0) {
                zd7Var.S = true;
                zd7Var.o(false);
                return;
            }
            zd7Var.b.setLayoutManager(zd7Var.getNeededLayoutManager());
        }
        if (z && !zd7Var.a()) {
            z = false;
        }
        zd7Var.o((!z || pd7Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        zd7 zd7Var = this.b;
        nd6 nd6Var = zd7Var.O;
        if (zd7Var.b.getLayoutManager() == zd7Var.d || !zd7Var.N) {
            return;
        }
        cm.r(nd6Var);
        cm.g3(nd6Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
