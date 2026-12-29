// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class rv6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final bw6 d;
    public final AbstractList e;
    public final my4 f;
    public final nk4 g;

    public rv6(my4 my4Var, nk4 nk4Var) {
        this.a = my4Var.b;
        this.c = my4Var.c;
        this.b = my4Var.a == 2;
        py4 py4Var = my4Var.d;
        this.d = py4Var != null ? nk4Var.I1(py4Var) : null;
        this.e = new fz4(my4Var.e, nk4Var);
        this.f = my4Var;
        this.g = nk4Var;
    }

    public rv6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
