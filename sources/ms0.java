// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ms0 {
    public final /* synthetic */ ps0 a;

    public ms0(ps0 ps0Var) {
        this.a = ps0Var;
    }

    public final void a() {
        n25 n25Var;
        ps0 ps0Var = this.a;
        js0 js0Var = ps0Var.n;
        n25Var = ((e) ps0Var).glassEngine;
        n25Var.g();
        fu fuVar = ps0Var.c;
        if (fuVar != null) {
            fuVar.invalidate();
        }
        if (ps0Var.s == null) {
            pl.r(js0Var);
            pl.f3(js0Var, 300L);
        }
    }
}
