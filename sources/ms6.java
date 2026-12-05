// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ms6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ws6 d;
    public final AbstractList e;
    public final kw4 f;
    public final ap3 g;

    public ms6(kw4 kw4Var, ap3 ap3Var) {
        this.a = kw4Var.b;
        this.c = kw4Var.c;
        this.b = kw4Var.a == 2;
        nw4 nw4Var = kw4Var.d;
        this.d = nw4Var != null ? ap3Var.C(nw4Var) : null;
        this.e = new ex4(kw4Var.e, ap3Var);
        this.f = kw4Var;
        this.g = ap3Var;
    }

    public ms6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
