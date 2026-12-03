// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum k1c extends q2c {
    public k1c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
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
            kl1Var.q();
            a0cVar.c = q2c.X;
        }
    }
}
