// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum v1c extends q2c {
    public v1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        qzb qzbVar = a0cVar.m;
        boolean o = kl1Var.o();
        w1c w1cVar = q2c.q0;
        if (o) {
            qzbVar.s();
            a0cVar.c = w1cVar;
            return;
        }
        char d = kl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            qzbVar.s();
            qzbVar.e.append((char) 65533);
            a0cVar.c = w1cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                a0cVar.l(this);
                qzbVar.s();
                a0cVar.j();
                a0cVar.c = q2c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            qzbVar.s();
            qzbVar.e.append(d);
            a0cVar.c = w1cVar;
        }
    }
}
