// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum u1c extends q2c {
    public u1c() {
        super("Doctype", 50);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        v1c v1cVar = q2c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            a0cVar.c = v1cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                a0cVar.m(this);
                a0cVar.c = v1cVar;
                return;
            }
            a0cVar.l(this);
        }
        a0cVar.m(this);
        a0cVar.m.s();
        a0cVar.j();
        a0cVar.c = q2c.a;
    }
}
