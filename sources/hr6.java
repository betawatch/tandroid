// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class hr6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final rr6 d;
    public final AbstractList e;
    public final hv4 f;
    public final eo3 g;

    public hr6(hv4 hv4Var, eo3 eo3Var) {
        this.a = hv4Var.b;
        this.c = hv4Var.c;
        this.b = hv4Var.a == 2;
        kv4 kv4Var = hv4Var.d;
        this.d = kv4Var != null ? eo3Var.B(kv4Var) : null;
        this.e = new aw4(hv4Var.e, eo3Var);
        this.f = hv4Var;
        this.g = eo3Var;
    }

    public hr6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
