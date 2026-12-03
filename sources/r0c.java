// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum r0c extends q2c {
    public r0c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            a0cVar.e();
            a0cVar.h.append(jl1Var.i());
            a0cVar.h("<" + jl1Var.i());
            a0cVar.a(q2c.R);
            return;
        }
        if (jl1Var.m('/')) {
            a0cVar.e();
            a0cVar.a(q2c.P);
        } else {
            a0cVar.f('<');
            a0cVar.c = q2c.L;
        }
    }
}
