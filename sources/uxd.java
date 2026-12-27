// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum uxd extends izd {
    public uxd() {
        super("AttributeName", 34);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        String h = hn1Var.h(izd.K0);
        nwd nwdVar = swdVar.i;
        String str = nwdVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        nwdVar.g = h;
        char d = hn1Var.d();
        if (d == 0) {
            swdVar.m(this);
            swdVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    swdVar.c = izd.i0;
                    return;
                }
                dxd dxdVar = izd.a;
                if (d == 65535) {
                    swdVar.l(this);
                    swdVar.c = dxdVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case q28.w0 /* 60 */:
                            break;
                        case q28.x0 /* 61 */:
                            swdVar.c = izd.d0;
                            break;
                        case q28.y0 /* 62 */:
                            swdVar.k();
                            swdVar.c = dxdVar;
                            break;
                        default:
                            swdVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            swdVar.m(this);
            swdVar.i.u(d);
            return;
        }
        swdVar.c = izd.c0;
    }
}
