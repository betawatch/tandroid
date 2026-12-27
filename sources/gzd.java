// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum gzd extends u0e {
    public gzd() {
        super("AttributeName", 34);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        String h = in1Var.h(u0e.K0);
        zxd zxdVar = eydVar.i;
        String str = zxdVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        zxdVar.g = h;
        char d = in1Var.d();
        if (d == 0) {
            eydVar.m(this);
            eydVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    eydVar.c = u0e.i0;
                    return;
                }
                pyd pydVar = u0e.a;
                if (d == 65535) {
                    eydVar.l(this);
                    eydVar.c = pydVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case e38.w0 /* 60 */:
                            break;
                        case e38.x0 /* 61 */:
                            eydVar.c = u0e.d0;
                            break;
                        case e38.y0 /* 62 */:
                            eydVar.k();
                            eydVar.c = pydVar;
                            break;
                        default:
                            eydVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            eydVar.m(this);
            eydVar.i.u(d);
            return;
        }
        eydVar.c = u0e.c0;
    }
}
