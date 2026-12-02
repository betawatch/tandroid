// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum m1c extends q2c {
    public m1c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.k("--")) {
            a0cVar.n.s();
            a0cVar.c = q2c.i0;
        } else if (jl1Var.l("DOCTYPE")) {
            a0cVar.c = q2c.o0;
        } else if (jl1Var.k("[CDATA[")) {
            a0cVar.e();
            a0cVar.c = q2c.E0;
        } else {
            a0cVar.m(this);
            a0cVar.a(q2c.g0);
        }
    }
}
