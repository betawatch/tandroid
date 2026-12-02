// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum p2c extends q2c {
    public p2c() {
        super("EndTagOpen", 8);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        boolean j = jl1Var.j();
        l0c l0cVar = q2c.a;
        if (j) {
            a0cVar.l(this);
            a0cVar.h("</");
            a0cVar.c = l0cVar;
        } else if (jl1Var.o()) {
            a0cVar.d(false);
            a0cVar.c = q2c.r;
        } else if (jl1Var.m('>')) {
            a0cVar.m(this);
            a0cVar.a(l0cVar);
        } else {
            a0cVar.m(this);
            a0cVar.a(q2c.g0);
        }
    }
}
