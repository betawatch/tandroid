// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum dec extends lfc {
    public dec() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        String h = qm1Var.h(lfc.L0);
        if (h.length() > 0) {
            vccVar.i.w(h);
        }
        char d = qm1Var.d();
        if (d == 0) {
            vccVar.m(this);
            vccVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                gdc gdcVar = lfc.a;
                if (d == 65535) {
                    vccVar.l(this);
                    vccVar.c = gdcVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = vccVar.c('>', true);
                        qcc qccVar = vccVar.i;
                        if (c != null) {
                            qccVar.x(c);
                            return;
                        } else {
                            qccVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case v18.w0 /* 60 */:
                            case v18.x0 /* 61 */:
                                break;
                            case v18.y0 /* 62 */:
                                vccVar.k();
                                vccVar.c = gdcVar;
                                break;
                            default:
                                vccVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            vccVar.m(this);
            vccVar.i.v(d);
            return;
        }
        vccVar.c = lfc.a0;
    }
}
