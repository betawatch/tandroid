// default package

import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class r9e {
    public final ld0 a;
    public final String b;
    public final la4 c;
    public final b7e d;
    public final s9e e;

    public r9e(ld0 ld0Var, String str, la4 la4Var, b7e b7eVar, s9e s9eVar) {
        this.a = ld0Var;
        this.b = str;
        this.c = la4Var;
        this.d = b7eVar;
        this.e = s9eVar;
    }

    public final void a(hc0 hc0Var, t9e t9eVar) {
        b7e b7eVar = this.d;
        if (b7eVar == null) {
            yaf.i("Null transformer");
            return;
        }
        s9e s9eVar = this.e;
        ei3 ei3Var = s9eVar.c;
        ld0 b = this.a.b(hc0Var.c);
        ic0 ic0Var = new ic0();
        ic0Var.h = new HashMap();
        ic0Var.f = Long.valueOf(s9eVar.a.t());
        ic0Var.g = Long.valueOf(s9eVar.b.t());
        ic0Var.a = this.b;
        ic0Var.e = new ea4(this.c, (byte[]) b7eVar.apply(hc0Var.b));
        ic0Var.c = hc0Var.a;
        bd0 bd0Var = hc0Var.d;
        if (bd0Var != null) {
            ic0Var.d = bd0Var.a;
        }
        ei3Var.b.execute(new xq1(ei3Var, b, t9eVar, ic0Var.b(), (byte) 12));
    }
}
