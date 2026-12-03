// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ls0 {
    public final /* synthetic */ os0 a;

    public ls0(os0 os0Var) {
        this.a = os0Var;
    }

    public final void a() {
        e25 e25Var;
        os0 os0Var = this.a;
        is0 is0Var = os0Var.n;
        e25Var = ((e) os0Var).glassEngine;
        e25Var.g();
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
