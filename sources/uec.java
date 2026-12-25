// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum uec extends hgc {
    public uec() {
        super("AfterAttributeName", 35);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        tec tecVar = hgc.b0;
        if (d == 0) {
            rdcVar.m(this);
            rdcVar.i.u((char) 65533);
            rdcVar.c = tecVar;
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
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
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
                        rdcVar.i.A();
                        mn1Var.q();
                        rdcVar.c = tecVar;
                        break;
                }
                return;
            }
            rdcVar.m(this);
            rdcVar.i.A();
            rdcVar.i.u(d);
            rdcVar.c = tecVar;
        }
    }
}
