// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class cs6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ms6 d;
    public final AbstractList e;
    public final cw4 f;
    public final yw4 g;

    public cs6(cw4 cw4Var, yw4 yw4Var) {
        this.a = cw4Var.b;
        this.c = cw4Var.c;
        this.b = cw4Var.a == 2;
        fw4 fw4Var = cw4Var.d;
        this.d = fw4Var != null ? yw4Var.a(fw4Var) : null;
        this.e = new vw4(cw4Var.e, yw4Var);
        this.f = cw4Var;
        this.g = yw4Var;
    }

    public cs6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
