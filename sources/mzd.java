// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum mzd extends u0e {
    public mzd() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        String h = in1Var.h(u0e.L0);
        if (h.length() > 0) {
            eydVar.i.w(h);
        }
        char d = in1Var.d();
        if (d == 0) {
            eydVar.m(this);
            eydVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                pyd pydVar = u0e.a;
                if (d == 65535) {
                    eydVar.l(this);
                    eydVar.c = pydVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = eydVar.c('>', true);
                        zxd zxdVar = eydVar.i;
                        if (c != null) {
                            zxdVar.x(c);
                            return;
                        } else {
                            zxdVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case e38.w0 /* 60 */:
                            case e38.x0 /* 61 */:
                                break;
                            case e38.y0 /* 62 */:
                                eydVar.k();
                                eydVar.c = pydVar;
                                break;
                            default:
                                eydVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            eydVar.m(this);
            eydVar.i.v(d);
            return;
        }
        eydVar.c = u0e.a0;
    }
}
