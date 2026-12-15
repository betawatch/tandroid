// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ju6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final uu6 d;
    public final AbstractList e;
    public final ix4 f;
    public final pd3 g;

    public ju6(ix4 ix4Var, pd3 pd3Var) {
        this.a = ix4Var.b;
        this.c = ix4Var.c;
        this.b = ix4Var.a == 2;
        lx4 lx4Var = ix4Var.d;
        this.d = lx4Var != null ? pd3Var.B(lx4Var) : null;
        this.e = new dy4(ix4Var.e, pd3Var);
        this.f = ix4Var;
        this.g = pd3Var;
    }

    public ju6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
