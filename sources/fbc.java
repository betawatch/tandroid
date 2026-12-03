// default package

import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fbc {
    public final rb0 a;
    public final String b;
    public final r54 c;
    public final w8c d;
    public final gbc e;

    public fbc(rb0 rb0Var, String str, r54 r54Var, w8c w8cVar, gbc gbcVar) {
        this.a = rb0Var;
        this.b = str;
        this.c = r54Var;
        this.d = w8cVar;
        this.e = gbcVar;
    }

    public final void a(na0 na0Var, hbc hbcVar) {
        w8c w8cVar = this.d;
        if (w8cVar == null) {
            h7d.j("Null transformer");
            return;
        }
        gbc gbcVar = this.e;
        re3 re3Var = gbcVar.c;
        rb0 b = this.a.b(na0Var.c);
        oa0 oa0Var = new oa0();
        oa0Var.h = new HashMap();
        oa0Var.f = Long.valueOf(gbcVar.a.e());
        oa0Var.g = Long.valueOf(gbcVar.b.e());
        oa0Var.a = this.b;
        oa0Var.e = new n54(this.c, (byte[]) w8cVar.apply(na0Var.b));
        oa0Var.c = na0Var.a;
        hb0 hb0Var = na0Var.d;
        if (hb0Var != null) {
            oa0Var.d = hb0Var.a;
        }
        re3Var.b.execute(new ep1(re3Var, b, hbcVar, oa0Var.b(), (byte) 12));
    }
}
