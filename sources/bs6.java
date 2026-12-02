// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
