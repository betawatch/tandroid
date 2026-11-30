// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum hzb extends p0c {
    public hzb() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        String h = kk1Var.h(p0c.I0);
        if (h.length() > 0) {
            zxbVar.i.w(h);
        }
        char d = kk1Var.d();
        if (d == 0) {
            zxbVar.m(this);
            zxbVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                kyb kybVar = p0c.a;
                if (d == 65535) {
                    zxbVar.l(this);
                    zxbVar.c = kybVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = zxbVar.c('>', true);
                        uxb uxbVar = zxbVar.i;
                        if (c != null) {
                            uxbVar.x(c);
                            return;
                        } else {
                            uxbVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case lq7.w0 /* 60 */:
                            case lq7.x0 /* 61 */:
                                break;
                            case lq7.y0 /* 62 */:
                                zxbVar.k();
                                zxbVar.c = kybVar;
                                break;
                            default:
                                zxbVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            zxbVar.m(this);
            zxbVar.i.v(d);
            return;
        }
        zxbVar.c = p0c.X;
    }
}
