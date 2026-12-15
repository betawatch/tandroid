// default package

import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ofc {
    public final cc0 a;
    public final String b;
    public final n64 c;
    public final edc d;
    public final pfc e;

    public ofc(cc0 cc0Var, String str, n64 n64Var, edc edcVar, pfc pfcVar) {
        this.a = cc0Var;
        this.b = str;
        this.c = n64Var;
        this.d = edcVar;
        this.e = pfcVar;
    }

    public final void a(ya0 ya0Var, qfc qfcVar) {
        edc edcVar = this.d;
        if (edcVar == null) {
            xad.f("Null transformer");
            return;
        }
        pfc pfcVar = this.e;
        nf3 nf3Var = pfcVar.c;
        cc0 b = this.a.b(ya0Var.c);
        za0 za0Var = new za0();
        za0Var.h = new HashMap();
        za0Var.f = Long.valueOf(pfcVar.a.c());
        za0Var.g = Long.valueOf(pfcVar.b.c());
        za0Var.a = this.b;
        za0Var.e = new j64(this.c, (byte[]) edcVar.apply(ya0Var.b));
        za0Var.c = ya0Var.a;
        sb0 sb0Var = ya0Var.d;
        if (sb0Var != null) {
            za0Var.d = sb0Var.a;
        }
        nf3Var.b.execute(new kp1(nf3Var, b, qfcVar, za0Var.b(), (byte) 12));
    }
}
