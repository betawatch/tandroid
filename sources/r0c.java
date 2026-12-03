// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum r0c extends q2c {
    public r0c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.o()) {
            a0cVar.e();
            a0cVar.h.append(kl1Var.i());
            a0cVar.h("<" + kl1Var.i());
            a0cVar.a(q2c.R);
            return;
        }
        if (kl1Var.m('/')) {
            a0cVar.e();
            a0cVar.a(q2c.P);
        } else {
            a0cVar.f('<');
            a0cVar.c = q2c.L;
        }
    }
}
