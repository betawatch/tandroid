// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kt0 {
    public final /* synthetic */ nt0 a;

    public kt0(nt0 nt0Var) {
        this.a = nt0Var;
    }

    public final void a() {
        b95 b95Var;
        nt0 nt0Var = this.a;
        it0 it0Var = nt0Var.n;
        b95Var = ((e) nt0Var).glassEngine;
        b95Var.g();
        gfa gfaVar = nt0Var.c;
        if (gfaVar != null) {
            gfaVar.invalidate();
        }
        if (nt0Var.s == null) {
            cm.r(it0Var);
            cm.g3(it0Var, 300L);
        }
    }
}
