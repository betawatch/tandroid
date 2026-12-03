// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum i0c extends q2c {
    public i0c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        if (d == '!') {
            a0cVar.h("<!");
            a0cVar.c = q2c.J;
        } else if (d == '/') {
            a0cVar.e();
            a0cVar.c = q2c.H;
        } else {
            a0cVar.h("<");
            kl1Var.q();
            a0cVar.c = q2c.f;
        }
    }
}
