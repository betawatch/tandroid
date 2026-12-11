// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class lt6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final vt6 d;
    public final AbstractList e;
    public final sw4 f;
    public final w64 g;

    public lt6(sw4 sw4Var, w64 w64Var) {
        this.a = sw4Var.b;
        this.c = sw4Var.c;
        this.b = sw4Var.a == 2;
        vw4 vw4Var = sw4Var.d;
        this.d = vw4Var != null ? w64Var.M(vw4Var) : null;
        this.e = new mx4(sw4Var.e, w64Var);
        this.f = sw4Var;
        this.g = w64Var;
    }

    public lt6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
