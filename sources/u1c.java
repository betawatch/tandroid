// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum u1c extends q2c {
    public u1c() {
        super("Doctype", 50);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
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
