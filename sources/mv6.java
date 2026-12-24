// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class mv6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final xv6 d;
    public final AbstractList e;
    public final px4 f;
    public final en4 g;

    public mv6(px4 px4Var, en4 en4Var) {
        this.a = px4Var.b;
        this.c = px4Var.c;
        this.b = px4Var.a == 2;
        sx4 sx4Var = px4Var.d;
        this.d = sx4Var != null ? en4Var.I(sx4Var) : null;
        this.e = new jy4(px4Var.e, en4Var);
        this.f = px4Var;
        this.g = en4Var;
    }

    public mv6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
