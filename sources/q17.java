// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class q17 {
    public final int a;
    public final boolean b;
    public final String c;
    public final a27 d;
    public final AbstractList e;
    public final r25 f;
    public final up4 g;

    public q17(r25 r25Var, up4 up4Var) {
        this.a = r25Var.b;
        this.c = r25Var.c;
        this.b = r25Var.a == 2;
        u25 u25Var = r25Var.d;
        this.d = u25Var != null ? up4Var.B(u25Var) : null;
        this.e = new k35(r25Var.e, up4Var);
        this.f = r25Var;
        this.g = up4Var;
    }

    public q17() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
