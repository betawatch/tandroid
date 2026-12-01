// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum n0c extends v1c {
    public n0c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        String h = wk1Var.h(v1c.I0);
        if (h.length() > 0) {
            fzbVar.i.w(h);
        }
        char d = wk1Var.d();
        if (d == 0) {
            fzbVar.m(this);
            fzbVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                qzb qzbVar = v1c.a;
                if (d == 65535) {
                    fzbVar.l(this);
                    fzbVar.c = qzbVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = fzbVar.c('>', true);
                        azb azbVar = fzbVar.i;
                        if (c != null) {
                            azbVar.x(c);
                            return;
                        } else {
                            azbVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case nr7.w0 /* 60 */:
                            case nr7.x0 /* 61 */:
                                break;
                            case nr7.y0 /* 62 */:
                                fzbVar.k();
                                fzbVar.c = qzbVar;
                                break;
                            default:
                                fzbVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            fzbVar.m(this);
            fzbVar.i.v(d);
            return;
        }
        fzbVar.c = v1c.X;
    }
}
