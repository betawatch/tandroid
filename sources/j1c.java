// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum j1c extends q2c {
    public j1c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        b1c b1cVar = q2c.X;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            a0cVar.c = b1cVar;
            return;
        }
        if (d == '/') {
            a0cVar.c = q2c.f0;
            return;
        }
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.k();
            a0cVar.c = l0cVar;
        } else if (d == 65535) {
            a0cVar.l(this);
            a0cVar.c = l0cVar;
        } else {
            a0cVar.m(this);
            kl1Var.q();
            a0cVar.c = b1cVar;
        }
    }
}
