// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum d1c extends q2c {
    public d1c() {
        super("AfterAttributeName", 35);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        c1c c1cVar = q2c.Y;
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.i.u((char) 65533);
            a0cVar.c = c1cVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    a0cVar.c = q2c.f0;
                    return;
                }
                l0c l0cVar = q2c.a;
                if (d == 65535) {
                    a0cVar.l(this);
                    a0cVar.c = l0cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case es7.w0 /* 60 */:
                        break;
                    case es7.x0 /* 61 */:
                        a0cVar.c = q2c.a0;
                        break;
                    case es7.y0 /* 62 */:
                        a0cVar.k();
                        a0cVar.c = l0cVar;
                        break;
                    default:
                        a0cVar.i.A();
                        kl1Var.q();
                        a0cVar.c = c1cVar;
                        break;
                }
                return;
            }
            a0cVar.m(this);
            a0cVar.i.A();
            a0cVar.i.u(d);
            a0cVar.c = c1cVar;
        }
    }
}
