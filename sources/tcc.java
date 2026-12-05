// default package

import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tcc {
    public final rb0 a;
    public final String b;
    public final r54 c;
    public final kac d;
    public final vcc e;

    public tcc(rb0 rb0Var, String str, r54 r54Var, kac kacVar, vcc vccVar) {
        this.a = rb0Var;
        this.b = str;
        this.c = r54Var;
        this.d = kacVar;
        this.e = vccVar;
    }

    public final void a(na0 na0Var, wcc wccVar) {
        kac kacVar = this.d;
        if (kacVar == null) {
            b8d.i("Null transformer");
            return;
        }
        vcc vccVar = this.e;
        qe3 qe3Var = vccVar.c;
        rb0 b = this.a.b(na0Var.c);
        oa0 oa0Var = new oa0();
        oa0Var.h = new HashMap();
        oa0Var.f = Long.valueOf(vccVar.a.e());
        oa0Var.g = Long.valueOf(vccVar.b.e());
        oa0Var.a = this.b;
        oa0Var.e = new n54(this.c, (byte[]) kacVar.apply(na0Var.b));
        oa0Var.c = na0Var.a;
        hb0 hb0Var = na0Var.d;
        if (hb0Var != null) {
            oa0Var.d = hb0Var.a;
        }
        qe3Var.b.execute(new dp1(qe3Var, b, wccVar, oa0Var.b(), (byte) 12));
    }
}
