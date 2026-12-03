// default package

import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ebc {
    public final qb0 a;
    public final String b;
    public final q54 c;
    public final v8c d;
    public final fbc e;

    public ebc(qb0 qb0Var, String str, q54 q54Var, v8c v8cVar, fbc fbcVar) {
        this.a = qb0Var;
        this.b = str;
        this.c = q54Var;
        this.d = v8cVar;
        this.e = fbcVar;
    }

    public final void a(ma0 ma0Var, gbc gbcVar) {
        v8c v8cVar = this.d;
        if (v8cVar == null) {
            g7d.j("Null transformer");
            return;
        }
        fbc fbcVar = this.e;
        qe3 qe3Var = fbcVar.c;
        qb0 b = this.a.b(ma0Var.c);
        na0 na0Var = new na0();
        na0Var.h = new HashMap();
        na0Var.f = Long.valueOf(fbcVar.a.e());
        na0Var.g = Long.valueOf(fbcVar.b.e());
        na0Var.a = this.b;
        na0Var.e = new m54(this.c, (byte[]) v8cVar.apply(ma0Var.b));
        na0Var.c = ma0Var.a;
        gb0 gb0Var = ma0Var.d;
        if (gb0Var != null) {
            na0Var.d = gb0Var.a;
        }
        qe3Var.b.execute(new cp1(qe3Var, b, gbcVar, na0Var.b(), (byte) 12));
    }
}
