// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum c1c extends q2c {
    public c1c() {
        super("AttributeName", 34);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        String h = kl1Var.h(q2c.H0);
        uzb uzbVar = a0cVar.i;
        String str = uzbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        uzbVar.g = h;
        char d = kl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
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
                            a0cVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            a0cVar.m(this);
            a0cVar.i.u(d);
            return;
        }
        a0cVar.c = q2c.Z;
    }
}
