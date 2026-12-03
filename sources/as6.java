// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class as6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ks6 d;
    public final AbstractList e;
    public final aw4 f;
    public final ww4 g;

    public as6(aw4 aw4Var, ww4 ww4Var) {
        this.a = aw4Var.b;
        this.c = aw4Var.c;
        this.b = aw4Var.a == 2;
        dw4 dw4Var = aw4Var.d;
        this.d = dw4Var != null ? ww4Var.a(dw4Var) : null;
        this.e = new tw4(aw4Var.e, ww4Var);
        this.f = aw4Var;
        this.g = ww4Var;
    }

    public as6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
