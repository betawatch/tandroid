// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum m1c extends q2c {
    public m1c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.k("--")) {
            a0cVar.n.s();
            a0cVar.c = q2c.i0;
        } else if (kl1Var.l("DOCTYPE")) {
            a0cVar.c = q2c.o0;
        } else if (kl1Var.k("[CDATA[")) {
            a0cVar.e();
            a0cVar.c = q2c.E0;
        } else {
            a0cVar.m(this);
            a0cVar.a(q2c.g0);
        }
    }
}
