// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum p1c extends q2c {
    public p1c() {
        super("Comment", 46);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        pzb pzbVar = a0cVar.n;
        char i = kl1Var.i();
        if (i == 0) {
            a0cVar.m(this);
            kl1Var.a();
            pzbVar.e.append((char) 65533);
        } else if (i == '-') {
            a0cVar.a(q2c.l0);
        } else {
            if (i != 65535) {
                pzbVar.e.append(kl1Var.g('-', 0));
                return;
            }
            a0cVar.l(this);
            a0cVar.i();
            a0cVar.c = q2c.a;
        }
    }
}
