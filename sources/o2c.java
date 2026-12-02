// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum o2c extends q2c {
    public o2c() {
        super("TagOpen", 7);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i == '!') {
            a0cVar.a(q2c.h0);
            return;
        }
        if (i == '/') {
            a0cVar.a(q2c.n);
            return;
        }
        if (i == '?') {
            a0cVar.a(q2c.g0);
            return;
        }
        if (jl1Var.o()) {
            a0cVar.d(true);
            a0cVar.c = q2c.r;
        } else {
            a0cVar.m(this);
            a0cVar.f('<');
            a0cVar.c = q2c.a;
        }
    }
}
