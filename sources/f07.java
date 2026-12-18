// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class f07 {
    public final int a;
    public final boolean b;
    public final String c;
    public final p07 d;
    public final AbstractList e;
    public final n15 f;
    public final br4 g;

    public f07(n15 n15Var, br4 br4Var) {
        this.a = n15Var.b;
        this.c = n15Var.c;
        this.b = n15Var.a == 2;
        q15 q15Var = n15Var.d;
        this.d = q15Var != null ? br4Var.A(q15Var) : null;
        this.e = new g25(n15Var.e, br4Var);
        this.f = n15Var;
        this.g = br4Var;
    }

    public f07() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
