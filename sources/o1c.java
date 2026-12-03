// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum o1c extends q2c {
    public o1c() {
        super("CommentStartDash", 45);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        pzb pzbVar = a0cVar.n;
        char d = kl1Var.d();
        p1c p1cVar = q2c.k0;
        if (d == 0) {
            a0cVar.m(this);
            pzbVar.e.append((char) 65533);
            a0cVar.c = p1cVar;
            return;
        }
        if (d == '-') {
            a0cVar.c = q2c.j0;
            return;
        }
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.m(this);
            a0cVar.i();
            a0cVar.c = l0cVar;
        } else if (d != 65535) {
            pzbVar.e.append(d);
            a0cVar.c = p1cVar;
        } else {
            a0cVar.l(this);
            a0cVar.i();
            a0cVar.c = l0cVar;
        }
    }
}
