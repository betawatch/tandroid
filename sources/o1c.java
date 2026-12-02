// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum o1c extends q2c {
    public o1c() {
        super("CommentStartDash", 45);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        qzb qzbVar = a0cVar.n;
        char d = jl1Var.d();
        p1c p1cVar = q2c.k0;
        if (d == 0) {
            a0cVar.m(this);
            qzbVar.e.append((char) 65533);
            a0cVar.c = p1cVar;
            return;
        }
        if (d == '-') {
            a0cVar.c = q2c.j0;
            return;
        }
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.m(this);
            a0cVar.i();
            a0cVar.c = l0cVar;
        } else if (d != 65535) {
            qzbVar.e.append(d);
            a0cVar.c = p1cVar;
        } else {
            a0cVar.l(this);
            a0cVar.i();
            a0cVar.c = l0cVar;
        }
    }
}
