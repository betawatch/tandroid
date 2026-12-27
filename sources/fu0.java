// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fu0 {
    public final /* synthetic */ iu0 a;

    public fu0(iu0 iu0Var) {
        this.a = iu0Var;
    }

    public final void a() {
        da5 da5Var;
        iu0 iu0Var = this.a;
        du0 du0Var = iu0Var.n;
        da5Var = ((e) iu0Var).glassEngine;
        da5Var.g();
        qfa qfaVar = iu0Var.c;
        if (qfaVar != null) {
            qfaVar.invalidate();
        }
        if (iu0Var.s == null) {
            an.r(du0Var);
            an.i3(du0Var, 300L);
        }
    }
}
