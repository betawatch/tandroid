// default package

import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class g4f {
    public final vc0 a;
    public final String b;
    public final w64 c;
    public final g1f d;
    public final h4f e;

    public g4f(vc0 vc0Var, String str, w64 w64Var, g1f g1fVar, h4f h4fVar) {
        this.a = vc0Var;
        this.b = str;
        this.c = w64Var;
        this.d = g1fVar;
        this.e = h4fVar;
    }

    public final void a(rb0 rb0Var, i4f i4fVar) {
        g1f g1fVar = this.d;
        if (g1fVar == null) {
            i3g.j("Null transformer");
            return;
        }
        h4f h4fVar = this.e;
        lf3 lf3Var = h4fVar.c;
        vc0 b = this.a.b(rb0Var.c);
        sb0 sb0Var = new sb0();
        sb0Var.h = new HashMap();
        sb0Var.f = Long.valueOf(h4fVar.a.f());
        sb0Var.g = Long.valueOf(h4fVar.b.f());
        sb0Var.a = this.b;
        sb0Var.e = new p64(this.c, (byte[]) g1fVar.apply(rb0Var.b));
        sb0Var.c = rb0Var.a;
        lc0 lc0Var = rb0Var.d;
        if (lc0Var != null) {
            sb0Var.d = lc0Var.a;
        }
        lf3Var.b.execute(new qp1(lf3Var, b, i4fVar, sb0Var.b(), (byte) 12));
    }
}
