// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ms0 {
    public final /* synthetic */ ps0 a;

    public ms0(ps0 ps0Var) {
        this.a = ps0Var;
    }

    public final void a() {
        f25 f25Var;
        ps0 ps0Var = this.a;
        js0 js0Var = ps0Var.n;
        f25Var = ((e) ps0Var).glassEngine;
        f25Var.g();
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
