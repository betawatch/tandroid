// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ir6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final sr6 d;
    public final AbstractList e;
    public final iv4 f;
    public final fo3 g;

    public ir6(iv4 iv4Var, fo3 fo3Var) {
        this.a = iv4Var.b;
        this.c = iv4Var.c;
        this.b = iv4Var.a == 2;
        lv4 lv4Var = iv4Var.d;
        this.d = lv4Var != null ? fo3Var.B(lv4Var) : null;
        this.e = new bw4(iv4Var.e, fo3Var);
        this.f = iv4Var;
        this.g = fo3Var;
    }

    public ir6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
