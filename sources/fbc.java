// default package

import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fbc {
    public final qb0 a;
    public final String b;
    public final q54 c;
    public final w8c d;
    public final gbc e;

    public fbc(qb0 qb0Var, String str, q54 q54Var, w8c w8cVar, gbc gbcVar) {
        this.a = qb0Var;
        this.b = str;
        this.c = q54Var;
        this.d = w8cVar;
        this.e = gbcVar;
    }

    public final void a(ma0 ma0Var, hbc hbcVar) {
        w8c w8cVar = this.d;
        if (w8cVar == null) {
            h7d.j("Null transformer");
            return;
        }
        gbc gbcVar = this.e;
        qe3 qe3Var = gbcVar.c;
        qb0 b = this.a.b(ma0Var.c);
        na0 na0Var = new na0();
        na0Var.h = new HashMap();
        na0Var.f = Long.valueOf(gbcVar.a.e());
        na0Var.g = Long.valueOf(gbcVar.b.e());
        na0Var.a = this.b;
        na0Var.e = new m54(this.c, (byte[]) w8cVar.apply(ma0Var.b));
        na0Var.c = ma0Var.a;
        gb0 gb0Var = ma0Var.d;
        if (gb0Var != null) {
            na0Var.d = gb0Var.a;
        }
        qe3Var.b.execute(new cp1(qe3Var, b, hbcVar, na0Var.b(), (byte) 12));
    }
}
