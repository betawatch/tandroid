// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum j0c extends v1c {
    public j0c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        n0c n0cVar = v1c.d0;
        if (d == 0) {
            fzbVar.m(this);
            fzbVar.i.v((char) 65533);
            fzbVar.c = n0cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                fzbVar.c = v1c.b0;
                return;
            }
            if (d != '`') {
                qzb qzbVar = v1c.a;
                if (d == 65535) {
                    fzbVar.l(this);
                    fzbVar.k();
                    fzbVar.c = qzbVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    wk1Var.q();
                    fzbVar.c = n0cVar;
                    return;
                }
                if (d == '\'') {
                    fzbVar.c = v1c.c0;
                    return;
                }
                switch (d) {
                    case nr7.w0 /* 60 */:
                    case nr7.x0 /* 61 */:
                        break;
                    case nr7.y0 /* 62 */:
                        fzbVar.m(this);
                        fzbVar.k();
                        fzbVar.c = qzbVar;
                        break;
                    default:
                        wk1Var.q();
                        fzbVar.c = n0cVar;
                        break;
                }
                return;
            }
            fzbVar.m(this);
            fzbVar.i.v(d);
            fzbVar.c = n0cVar;
        }
    }
}
