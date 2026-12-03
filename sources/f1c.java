// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum f1c extends q2c {
    public f1c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        String g = kl1Var.g(q2c.G0);
        int length = g.length();
        uzb uzbVar = a0cVar.i;
        if (length > 0) {
            uzbVar.w(g);
        } else {
            uzbVar.j = true;
        }
        char d = kl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            a0cVar.c = q2c.e0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                a0cVar.i.v(d);
                return;
            } else {
                a0cVar.l(this);
                a0cVar.c = q2c.a;
                return;
            }
        }
        int[] c = a0cVar.c('\"', true);
        uzb uzbVar2 = a0cVar.i;
        if (c != null) {
            uzbVar2.x(c);
        } else {
            uzbVar2.v('&');
        }
    }
}
