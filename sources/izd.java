// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum izd extends u0e {
    public izd() {
        super("BeforeAttributeValue", 36);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        mzd mzdVar = u0e.g0;
        if (d == 0) {
            eydVar.m(this);
            eydVar.i.v((char) 65533);
            eydVar.c = mzdVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                eydVar.c = u0e.e0;
                return;
            }
            if (d != '`') {
                pyd pydVar = u0e.a;
                if (d == 65535) {
                    eydVar.l(this);
                    eydVar.k();
                    eydVar.c = pydVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    in1Var.q();
                    eydVar.c = mzdVar;
                    return;
                }
                if (d == '\'') {
                    eydVar.c = u0e.f0;
                    return;
                }
                switch (d) {
                    case e38.w0 /* 60 */:
                    case e38.x0 /* 61 */:
                        break;
                    case e38.y0 /* 62 */:
                        eydVar.m(this);
                        eydVar.k();
                        eydVar.c = pydVar;
                        break;
                    default:
                        in1Var.q();
                        eydVar.c = mzdVar;
                        break;
                }
                return;
            }
            eydVar.m(this);
            eydVar.i.v(d);
            eydVar.c = mzdVar;
        }
    }
}
