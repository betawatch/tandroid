// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class gu6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final qu6 d;
    public final AbstractList e;
    public final fx4 f;
    public final pd3 g;

    public gu6(fx4 fx4Var, pd3 pd3Var) {
        this.a = fx4Var.b;
        this.c = fx4Var.c;
        this.b = fx4Var.a == 2;
        ix4 ix4Var = fx4Var.d;
        this.d = ix4Var != null ? pd3Var.B(ix4Var) : null;
        this.e = new ay4(fx4Var.e, pd3Var);
        this.f = fx4Var;
        this.g = pd3Var;
    }

    public gu6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
