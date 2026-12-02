// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum k1c extends q2c {
    public k1c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.i.l = true;
            a0cVar.k();
            a0cVar.c = l0cVar;
        } else if (d == 65535) {
            a0cVar.l(this);
            a0cVar.c = l0cVar;
        } else {
            a0cVar.m(this);
            jl1Var.q();
            a0cVar.c = q2c.X;
        }
    }
}
