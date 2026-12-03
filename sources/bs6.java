// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class bs6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ls6 d;
    public final AbstractList e;
    public final bw4 f;
    public final xw4 g;

    public bs6(bw4 bw4Var, xw4 xw4Var) {
        this.a = bw4Var.b;
        this.c = bw4Var.c;
        this.b = bw4Var.a == 2;
        ew4 ew4Var = bw4Var.d;
        this.d = ew4Var != null ? xw4Var.a(ew4Var) : null;
        this.e = new uw4(bw4Var.e, xw4Var);
        this.f = bw4Var;
        this.g = xw4Var;
    }

    public bs6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
