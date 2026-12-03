// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ls0 {
    public final /* synthetic */ os0 a;

    public ls0(os0 os0Var) {
        this.a = os0Var;
    }

    public final void a() {
        d25 d25Var;
        os0 os0Var = this.a;
        is0 is0Var = os0Var.n;
        d25Var = ((e) os0Var).glassEngine;
        d25Var.g();
        eu euVar = os0Var.c;
        if (euVar != null) {
            euVar.invalidate();
        }
        if (os0Var.s == null) {
            ol.r(is0Var);
            ol.e3(is0Var, 300L);
        }
    }
}
