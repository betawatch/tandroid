// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class bq6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final lq6 d;
    public final AbstractList e;
    public final lu4 f;
    public final ci4 g;

    public bq6(lu4 lu4Var, ci4 ci4Var) {
        this.a = lu4Var.b;
        this.c = lu4Var.c;
        this.b = lu4Var.a == 2;
        ou4 ou4Var = lu4Var.d;
        this.d = ou4Var != null ? ci4Var.M(ou4Var) : null;
        this.e = new ev4(lu4Var.e, ci4Var);
        this.f = lu4Var;
        this.g = ci4Var;
    }

    public bq6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
