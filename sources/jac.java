// default package

import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jac {
    public final db0 a;
    public final String b;
    public final w44 c;
    public final b8c d;
    public final kac e;

    public jac(db0 db0Var, String str, w44 w44Var, b8c b8cVar, kac kacVar) {
        this.a = db0Var;
        this.b = str;
        this.c = w44Var;
        this.d = b8cVar;
        this.e = kacVar;
    }

    public final void a(z90 z90Var, lac lacVar) {
        b8c b8cVar = this.d;
        if (b8cVar == null) {
            s5d.j("Null transformer");
            return;
        }
        kac kacVar = this.e;
        xd3 xd3Var = kacVar.c;
        db0 b = this.a.b(z90Var.c);
        aa0 aa0Var = new aa0();
        aa0Var.h = new HashMap();
        aa0Var.f = Long.valueOf(kacVar.a.e());
        aa0Var.g = Long.valueOf(kacVar.b.e());
        aa0Var.a = this.b;
        aa0Var.e = new s44(this.c, (byte[]) b8cVar.apply(z90Var.b));
        aa0Var.c = z90Var.a;
        ta0 ta0Var = z90Var.d;
        if (ta0Var != null) {
            aa0Var.d = ta0Var.a;
        }
        xd3Var.b.execute(new po1(xd3Var, b, lacVar, aa0Var.b(), (byte) 12));
    }
}
