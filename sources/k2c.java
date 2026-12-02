// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum k2c extends q2c {
    public k2c() {
        super("BogusDoctype", 65);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.j();
            a0cVar.c = l0cVar;
        } else {
            if (d != 65535) {
                return;
            }
            a0cVar.j();
            a0cVar.c = l0cVar;
        }
    }
}
