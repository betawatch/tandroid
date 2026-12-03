// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum a2c extends q2c {
    public a2c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        qzb qzbVar = a0cVar.m;
        char d = kl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            qzbVar.f.append((char) 65533);
            return;
        }
        if (d == '\"') {
            a0cVar.c = q2c.w0;
            return;
        }
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.m(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
        } else {
            if (d != 65535) {
                qzbVar.f.append(d);
                return;
            }
            a0cVar.l(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
        }
    }
}
