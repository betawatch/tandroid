// default package

import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hfc {
    public final cc0 a;
    public final String b;
    public final l64 c;
    public final xcc d;
    public final ifc e;

    public hfc(cc0 cc0Var, String str, l64 l64Var, xcc xccVar, ifc ifcVar) {
        this.a = cc0Var;
        this.b = str;
        this.c = l64Var;
        this.d = xccVar;
        this.e = ifcVar;
    }

    public final void a(ya0 ya0Var, jfc jfcVar) {
        xcc xccVar = this.d;
        if (xccVar == null) {
            oad.f("Null transformer");
            return;
        }
        ifc ifcVar = this.e;
        nf3 nf3Var = ifcVar.c;
        cc0 b = this.a.b(ya0Var.c);
        za0 za0Var = new za0();
        za0Var.h = new HashMap();
        za0Var.f = Long.valueOf(ifcVar.a.c());
        za0Var.g = Long.valueOf(ifcVar.b.c());
        za0Var.a = this.b;
        za0Var.e = new h64(this.c, (byte[]) xccVar.apply(ya0Var.b));
        za0Var.c = ya0Var.a;
        sb0 sb0Var = ya0Var.d;
        if (sb0Var != null) {
            za0Var.d = sb0Var.a;
        }
        nf3Var.b.execute(new kp1(nf3Var, b, jfcVar, za0Var.b(), (byte) 12));
    }
}
