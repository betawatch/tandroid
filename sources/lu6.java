// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class lu6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final wu6 d;
    public final AbstractList e;
    public final kx4 f;
    public final pd3 g;

    public lu6(kx4 kx4Var, pd3 pd3Var) {
        this.a = kx4Var.b;
        this.c = kx4Var.c;
        this.b = kx4Var.a == 2;
        nx4 nx4Var = kx4Var.d;
        this.d = nx4Var != null ? pd3Var.B(nx4Var) : null;
        this.e = new fy4(kx4Var.e, pd3Var);
        this.f = kx4Var;
        this.g = pd3Var;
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
