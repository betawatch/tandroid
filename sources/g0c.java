// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum g0c extends q2c {
    public g0c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.o()) {
            a0cVar.d(false);
            a0cVar.c = q2c.F;
        } else {
            a0cVar.h("</");
            a0cVar.c = q2c.e;
        }
    }
}
