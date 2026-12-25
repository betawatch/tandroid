// default package

import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class epc {
    public final nd0 a;
    public final String b;
    public final pa4 c;
    public final pmc d;
    public final fpc e;

    public epc(nd0 nd0Var, String str, pa4 pa4Var, pmc pmcVar, fpc fpcVar) {
        this.a = nd0Var;
        this.b = str;
        this.c = pa4Var;
        this.d = pmcVar;
        this.e = fpcVar;
    }

    public final void a(jc0 jc0Var, gpc gpcVar) {
        pmc pmcVar = this.d;
        if (pmcVar == null) {
            pod.j("Null transformer");
            return;
        }
        fpc fpcVar = this.e;
        li3 li3Var = fpcVar.c;
        nd0 b = this.a.b(jc0Var.c);
        kc0 kc0Var = new kc0();
        kc0Var.h = new HashMap();
        kc0Var.f = Long.valueOf(fpcVar.a.u());
        kc0Var.g = Long.valueOf(fpcVar.b.u());
        kc0Var.a = this.b;
        kc0Var.e = new ia4(this.c, (byte[]) pmcVar.apply(jc0Var.b));
        kc0Var.c = jc0Var.a;
        dd0 dd0Var = jc0Var.d;
        if (dd0Var != null) {
            kc0Var.d = dd0Var.a;
        }
        li3Var.b.execute(new br1(li3Var, b, gpcVar, kc0Var.b(), (byte) 12));
    }
}
