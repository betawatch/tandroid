// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum h0c extends v1c {
    public h0c() {
        super("AttributeName", 34);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        String h = wk1Var.h(v1c.H0);
        azb azbVar = fzbVar.i;
        String str = azbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        azbVar.g = h;
        char d = wk1Var.d();
        if (d == 0) {
            fzbVar.m(this);
            fzbVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case nr7.w0 /* 60 */:
                            break;
                        case nr7.x0 /* 61 */:
                            fzbVar.c = v1c.a0;
                            break;
                        case nr7.y0 /* 62 */:
                            fzbVar.k();
                            fzbVar.c = qzbVar;
                            break;
                        default:
                            fzbVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            fzbVar.m(this);
            fzbVar.i.u(d);
            return;
        }
        fzbVar.c = v1c.Z;
    }
}
