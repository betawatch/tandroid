// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ur6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ds6 d;
    public final AbstractList e;
    public final wv4 f;
    public final bn3 g;

    public ur6(wv4 wv4Var, bn3 bn3Var) {
        this.a = wv4Var.b;
        this.c = wv4Var.c;
        this.b = wv4Var.a == 2;
        zv4 zv4Var = wv4Var.d;
        this.d = zv4Var != null ? bn3Var.o(zv4Var) : null;
        this.e = new pw4(wv4Var.e, bn3Var);
        this.f = wv4Var;
        this.g = bn3Var;
    }

    public ur6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
