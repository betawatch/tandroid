// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum o2c extends q2c {
    public o2c() {
        super("TagOpen", 7);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char i = kl1Var.i();
        if (i == '!') {
            a0cVar.a(q2c.h0);
            return;
        }
        if (i == '/') {
            a0cVar.a(q2c.n);
            return;
        }
        if (i == '?') {
            a0cVar.a(q2c.g0);
            return;
        }
        if (kl1Var.o()) {
            a0cVar.d(true);
            a0cVar.c = q2c.r;
        } else {
            a0cVar.m(this);
            a0cVar.f('<');
            a0cVar.c = q2c.a;
        }
    }
}
