// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum p0c extends x1c {
    public p0c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        String h = wk1Var.h(x1c.I0);
        if (h.length() > 0) {
            hzbVar.i.w(h);
        }
        char d = wk1Var.d();
        if (d == 0) {
            hzbVar.m(this);
            hzbVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                szb szbVar = x1c.a;
                if (d == 65535) {
                    hzbVar.l(this);
                    hzbVar.c = szbVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = hzbVar.c('>', true);
                        czb czbVar = hzbVar.i;
                        if (c != null) {
                            czbVar.x(c);
                            return;
                        } else {
                            czbVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case or7.w0 /* 60 */:
                            case or7.x0 /* 61 */:
                                break;
                            case or7.y0 /* 62 */:
                                hzbVar.k();
                                hzbVar.c = szbVar;
                                break;
                            default:
                                hzbVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            hzbVar.m(this);
            hzbVar.i.v(d);
            return;
        }
        hzbVar.c = x1c.X;
    }
}
