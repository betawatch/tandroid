// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum g0c extends v1c {
    public g0c() {
        super("BeforeAttributeName", 33);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        h0c h0cVar = v1c.Y;
        if (d == 0) {
            fzbVar.m(this);
            fzbVar.i.A();
            wk1Var.q();
            fzbVar.c = h0cVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    fzbVar.c = v1c.f0;
                    return;
                }
                qzb qzbVar = v1c.a;
                if (d == 65535) {
                    fzbVar.l(this);
                    fzbVar.c = qzbVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case nr7.w0 /* 60 */:
                    case nr7.x0 /* 61 */:
                        break;
                    case nr7.y0 /* 62 */:
                        fzbVar.k();
                        fzbVar.c = qzbVar;
                        break;
                    default:
                        fzbVar.i.A();
                        wk1Var.q();
                        fzbVar.c = h0cVar;
                        break;
                }
                return;
            }
            fzbVar.m(this);
            fzbVar.i.A();
            fzbVar.i.u(d);
            fzbVar.c = h0cVar;
        }
    }
}
