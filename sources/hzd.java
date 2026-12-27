// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum hzd extends u0e {
    public hzd() {
        super("AfterAttributeName", 35);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        gzd gzdVar = u0e.b0;
        if (d == 0) {
            eydVar.m(this);
            eydVar.i.u((char) 65533);
            eydVar.c = gzdVar;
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
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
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
                        eydVar.i.A();
                        in1Var.q();
                        eydVar.c = gzdVar;
                        break;
                }
                return;
            }
            eydVar.m(this);
            eydVar.i.A();
            eydVar.i.u(d);
            eydVar.c = gzdVar;
        }
    }
}
