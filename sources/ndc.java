// default package

import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ndc {
    public final bc0 a;
    public final String b;
    public final x54 c;
    public final ebc d;
    public final pdc e;

    public ndc(bc0 bc0Var, String str, x54 x54Var, ebc ebcVar, pdc pdcVar) {
        this.a = bc0Var;
        this.b = str;
        this.c = x54Var;
        this.d = ebcVar;
        this.e = pdcVar;
    }

    public final void a(xa0 xa0Var, qdc qdcVar) {
        ebc ebcVar = this.d;
        if (ebcVar == null) {
            t8d.i("Null transformer");
            return;
        }
        pdc pdcVar = this.e;
        ze3 ze3Var = pdcVar.c;
        bc0 b = this.a.b(xa0Var.c);
        ya0 ya0Var = new ya0();
        ya0Var.h = new HashMap();
        ya0Var.f = Long.valueOf(pdcVar.a.d());
        ya0Var.g = Long.valueOf(pdcVar.b.d());
        ya0Var.a = this.b;
        ya0Var.e = new t54(this.c, (byte[]) ebcVar.apply(xa0Var.b));
        ya0Var.c = xa0Var.a;
        rb0 rb0Var = xa0Var.d;
        if (rb0Var != null) {
            ya0Var.d = rb0Var.a;
        }
        ze3Var.b.execute(new lp1(ze3Var, b, qdcVar, ya0Var.b(), (byte) 12));
    }
}
