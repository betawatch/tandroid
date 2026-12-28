// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o0f {
    public final vc0 a;
    public final String b;
    public final v64 c;
    public final dye d;
    public final p0f e;

    public o0f(vc0 vc0Var, String str, v64 v64Var, dye dyeVar, p0f p0fVar) {
        this.a = vc0Var;
        this.b = str;
        this.c = v64Var;
        this.d = dyeVar;
        this.e = p0fVar;
    }

    public final void a(rb0 rb0Var, q0f q0fVar) {
        dye dyeVar = this.d;
        if (dyeVar == null) {
            i1g.h("Null transformer");
            return;
        }
        p0f p0fVar = this.e;
        kf3 kf3Var = p0fVar.c;
        vc0 b = this.a.b(rb0Var.c);
        sb0 sb0Var = new sb0();
        sb0Var.h = new HashMap();
        sb0Var.f = Long.valueOf(p0fVar.a.f());
        sb0Var.g = Long.valueOf(p0fVar.b.f());
        sb0Var.a = this.b;
        sb0Var.e = new o64(this.c, (byte[]) dyeVar.apply(rb0Var.b));
        sb0Var.c = rb0Var.a;
        lc0 lc0Var = rb0Var.d;
        if (lc0Var != null) {
            sb0Var.d = lc0Var.a;
        }
        kf3Var.b.execute(new mp1(kf3Var, b, q0fVar, sb0Var.b(), (byte) 12));
    }
}
