// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
