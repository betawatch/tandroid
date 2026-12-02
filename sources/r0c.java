// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
