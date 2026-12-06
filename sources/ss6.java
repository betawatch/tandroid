// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ss6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ct6 d;
    public final AbstractList e;
    public final pw4 f;
    public final mx4 g;

    public ss6(pw4 pw4Var, mx4 mx4Var) {
        this.a = pw4Var.b;
        this.c = pw4Var.c;
        this.b = pw4Var.a == 2;
        sw4 sw4Var = pw4Var.d;
        this.d = sw4Var != null ? mx4Var.a(sw4Var) : null;
        this.e = new jx4(pw4Var.e, mx4Var);
        this.f = pw4Var;
        this.g = mx4Var;
    }

    public ss6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
