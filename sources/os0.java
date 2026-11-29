// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class os0 {
    public final /* synthetic */ rs0 a;

    public os0(rs0 rs0Var) {
        this.a = rs0Var;
    }

    public final void a() {
        o05 o05Var;
        rs0 rs0Var = this.a;
        ls0 ls0Var = rs0Var.n;
        o05Var = ((e) rs0Var).glassEngine;
        o05Var.g();
        su suVar = rs0Var.c;
        if (suVar != null) {
            suVar.invalidate();
        }
        if (rs0Var.s == null) {
            hm.r(ls0Var);
            hm.d3(ls0Var, 300L);
        }
    }
}
