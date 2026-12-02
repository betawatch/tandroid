// default package

import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mac {
    public final db0 a;
    public final String b;
    public final v44 c;
    public final d8c d;
    public final nac e;

    public mac(db0 db0Var, String str, v44 v44Var, d8c d8cVar, nac nacVar) {
        this.a = db0Var;
        this.b = str;
        this.c = v44Var;
        this.d = d8cVar;
        this.e = nacVar;
    }

    public final void a(z90 z90Var, oac oacVar) {
        d8c d8cVar = this.d;
        if (d8cVar == null) {
            u5d.j("Null transformer");
            return;
        }
        nac nacVar = this.e;
        xd3 xd3Var = nacVar.c;
        db0 b = this.a.b(z90Var.c);
        aa0 aa0Var = new aa0();
        aa0Var.h = new HashMap();
        aa0Var.f = Long.valueOf(nacVar.a.e());
        aa0Var.g = Long.valueOf(nacVar.b.e());
        aa0Var.a = this.b;
        aa0Var.e = new r44(this.c, (byte[]) d8cVar.apply(z90Var.b));
        aa0Var.c = z90Var.a;
        ta0 ta0Var = z90Var.d;
        if (ta0Var != null) {
            aa0Var.d = ta0Var.a;
        }
        xd3Var.b.execute(new po1(xd3Var, b, oacVar, aa0Var.b(), (byte) 12));
    }
}
