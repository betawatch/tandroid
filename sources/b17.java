// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class b17 {
    public final int a;
    public final boolean b;
    public final String c;
    public final l17 d;
    public final AbstractList e;
    public final p25 f;
    public final sp4 g;

    public b17(p25 p25Var, sp4 sp4Var) {
        this.a = p25Var.b;
        this.c = p25Var.c;
        this.b = p25Var.a == 2;
        s25 s25Var = p25Var.d;
        this.d = s25Var != null ? sp4Var.B(s25Var) : null;
        this.e = new i35(p25Var.e, sp4Var);
        this.f = p25Var;
        this.g = sp4Var;
    }

    public b17() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
