// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fu0 {
    public final /* synthetic */ iu0 a;

    public fu0(iu0 iu0Var) {
        this.a = iu0Var;
    }

    public final void a() {
        ea5 ea5Var;
        iu0 iu0Var = this.a;
        du0 du0Var = iu0Var.n;
        ea5Var = ((e) iu0Var).glassEngine;
        ea5Var.g();
        pga pgaVar = iu0Var.c;
        if (pgaVar != null) {
            pgaVar.invalidate();
        }
        if (iu0Var.s == null) {
            an.r(du0Var);
            an.i3(du0Var, 300L);
        }
    }
}
