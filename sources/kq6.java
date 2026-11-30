// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class kq6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final uq6 d;
    public final AbstractList e;
    public final lu4 f;
    public final zh4 g;

    public kq6(lu4 lu4Var, zh4 zh4Var) {
        this.a = lu4Var.b;
        this.c = lu4Var.c;
        this.b = lu4Var.a == 2;
        ou4 ou4Var = lu4Var.d;
        this.d = ou4Var != null ? zh4Var.M(ou4Var) : null;
        this.e = new ev4(lu4Var.e, zh4Var);
        this.f = lu4Var;
        this.g = zh4Var;
    }

    public kq6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
