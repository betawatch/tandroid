// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class lu6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final uu6 d;
    public final AbstractList e;
    public final ly4 f;
    public final mk4 g;

    public lu6(ly4 ly4Var, mk4 mk4Var) {
        this.a = ly4Var.b;
        this.c = ly4Var.c;
        this.b = ly4Var.a == 2;
        oy4 oy4Var = ly4Var.d;
        this.d = oy4Var != null ? mk4Var.H1(oy4Var) : null;
        this.e = new ez4(ly4Var.e, mk4Var);
        this.f = ly4Var;
        this.g = mk4Var;
    }

    public lu6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
