// default package

import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nqc {
    public final nd0 a;
    public final String b;
    public final ra4 c;
    public final xnc d;
    public final oqc e;

    public nqc(nd0 nd0Var, String str, ra4 ra4Var, xnc xncVar, oqc oqcVar) {
        this.a = nd0Var;
        this.b = str;
        this.c = ra4Var;
        this.d = xncVar;
        this.e = oqcVar;
    }

    public final void a(jc0 jc0Var, pqc pqcVar) {
        xnc xncVar = this.d;
        if (xncVar == null) {
            uod.j("Null transformer");
            return;
        }
        oqc oqcVar = this.e;
        ni3 ni3Var = oqcVar.c;
        nd0 b = this.a.b(jc0Var.c);
        kc0 kc0Var = new kc0();
        kc0Var.h = new HashMap();
        kc0Var.f = Long.valueOf(oqcVar.a.u());
        kc0Var.g = Long.valueOf(oqcVar.b.u());
        kc0Var.a = this.b;
        kc0Var.e = new ka4(this.c, (byte[]) xncVar.apply(jc0Var.b));
        kc0Var.c = jc0Var.a;
        dd0 dd0Var = jc0Var.d;
        if (dd0Var != null) {
            kc0Var.d = dd0Var.a;
        }
        ni3Var.b.execute(new dr1(ni3Var, b, pqcVar, kc0Var.b(), (byte) 12));
    }
}
