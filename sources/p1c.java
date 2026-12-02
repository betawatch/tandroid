// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum p1c extends q2c {
    public p1c() {
        super("Comment", 46);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        qzb qzbVar = a0cVar.n;
        char i = jl1Var.i();
        if (i == 0) {
            a0cVar.m(this);
            jl1Var.a();
            qzbVar.e.append((char) 65533);
        } else if (i == '-') {
            a0cVar.a(q2c.l0);
        } else {
            if (i != 65535) {
                qzbVar.e.append(jl1Var.g('-', 0));
                return;
            }
            a0cVar.l(this);
            a0cVar.i();
            a0cVar.c = q2c.a;
        }
    }
}
