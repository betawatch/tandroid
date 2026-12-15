// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class iu6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final tu6 d;
    public final AbstractList e;
    public final hx4 f;
    public final pd3 g;

    public iu6(hx4 hx4Var, pd3 pd3Var) {
        this.a = hx4Var.b;
        this.c = hx4Var.c;
        this.b = hx4Var.a == 2;
        kx4 kx4Var = hx4Var.d;
        this.d = kx4Var != null ? pd3Var.B(kx4Var) : null;
        this.e = new cy4(hx4Var.e, pd3Var);
        this.f = hx4Var;
        this.g = pd3Var;
    }

    public iu6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
