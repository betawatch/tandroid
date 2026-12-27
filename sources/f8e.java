// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f8e {
    public final ld0 a;
    public final String b;
    public final ka4 c;
    public final p5e d;
    public final g8e e;

    public f8e(ld0 ld0Var, String str, ka4 ka4Var, p5e p5eVar, g8e g8eVar) {
        this.a = ld0Var;
        this.b = str;
        this.c = ka4Var;
        this.d = p5eVar;
        this.e = g8eVar;
    }

    public final void a(hc0 hc0Var, h8e h8eVar) {
        p5e p5eVar = this.d;
        if (p5eVar == null) {
            j9f.i("Null transformer");
            return;
        }
        g8e g8eVar = this.e;
        di3 di3Var = g8eVar.c;
        ld0 b = this.a.b(hc0Var.c);
        ic0 ic0Var = new ic0();
        ic0Var.h = new HashMap();
        ic0Var.f = Long.valueOf(g8eVar.a.t());
        ic0Var.g = Long.valueOf(g8eVar.b.t());
        ic0Var.a = this.b;
        ic0Var.e = new da4(this.c, (byte[]) p5eVar.apply(hc0Var.b));
        ic0Var.c = hc0Var.a;
        bd0 bd0Var = hc0Var.d;
        if (bd0Var != null) {
            ic0Var.d = bd0Var.a;
        }
        di3Var.b.execute(new wq1(di3Var, b, h8eVar, ic0Var.b(), (byte) 12));
    }
}
