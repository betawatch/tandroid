// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum tec extends hgc {
    public tec() {
        super("AttributeName", 34);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        String h = mn1Var.h(hgc.K0);
        mdc mdcVar = rdcVar.i;
        String str = mdcVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        mdcVar.g = h;
        char d = mn1Var.d();
        if (d == 0) {
            rdcVar.m(this);
            rdcVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    rdcVar.c = hgc.i0;
                    return;
                }
                cec cecVar = hgc.a;
                if (d == 65535) {
                    rdcVar.l(this);
                    rdcVar.c = cecVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case v28.w0 /* 60 */:
                            break;
                        case v28.x0 /* 61 */:
                            rdcVar.c = hgc.d0;
                            break;
                        case v28.y0 /* 62 */:
                            rdcVar.k();
                            rdcVar.c = cecVar;
                            break;
                        default:
                            rdcVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            rdcVar.m(this);
            rdcVar.i.u(d);
            return;
        }
        rdcVar.c = hgc.c0;
    }
}
