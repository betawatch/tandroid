// default package

import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class sfc {
    public final cc0 a;
    public final String b;
    public final o64 c;
    public final idc d;
    public final tfc e;

    public sfc(cc0 cc0Var, String str, o64 o64Var, idc idcVar, tfc tfcVar) {
        this.a = cc0Var;
        this.b = str;
        this.c = o64Var;
        this.d = idcVar;
        this.e = tfcVar;
    }

    public final void a(ya0 ya0Var, ufc ufcVar) {
        idc idcVar = this.d;
        if (idcVar == null) {
            bbd.f("Null transformer");
            return;
        }
        tfc tfcVar = this.e;
        nf3 nf3Var = tfcVar.c;
        cc0 b = this.a.b(ya0Var.c);
        za0 za0Var = new za0();
        za0Var.h = new HashMap();
        za0Var.f = Long.valueOf(tfcVar.a.c());
        za0Var.g = Long.valueOf(tfcVar.b.c());
        za0Var.a = this.b;
        za0Var.e = new k64(this.c, (byte[]) idcVar.apply(ya0Var.b));
        za0Var.c = ya0Var.a;
        sb0 sb0Var = ya0Var.d;
        if (sb0Var != null) {
            za0Var.d = sb0Var.a;
        }
        nf3Var.b.execute(new kp1(nf3Var, b, ufcVar, za0Var.b(), (byte) 12));
    }
}
