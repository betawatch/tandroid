// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum i1c extends q2c {
    public i1c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        String h = kl1Var.h(q2c.I0);
        if (h.length() > 0) {
            a0cVar.i.w(h);
        }
        char d = kl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                l0c l0cVar = q2c.a;
                if (d == 65535) {
                    a0cVar.l(this);
                    a0cVar.c = l0cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = a0cVar.c('>', true);
                        uzb uzbVar = a0cVar.i;
                        if (c != null) {
                            uzbVar.x(c);
                            return;
                        } else {
                            uzbVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case es7.w0 /* 60 */:
                            case es7.x0 /* 61 */:
                                break;
                            case es7.y0 /* 62 */:
                                a0cVar.k();
                                a0cVar.c = l0cVar;
                                break;
                            default:
                                a0cVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            a0cVar.m(this);
            a0cVar.i.v(d);
            return;
        }
        a0cVar.c = q2c.X;
    }
}
