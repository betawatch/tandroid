// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum qyd extends izd {
    public qyd() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char d = hn1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            swdVar.c = izd.w0;
            return;
        }
        if (d == '\"') {
            swdVar.m(this);
            swdVar.c = izd.x0;
            return;
        }
        if (d == '\'') {
            swdVar.m(this);
            swdVar.c = izd.y0;
            return;
        }
        dxd dxdVar = izd.a;
        if (d == '>') {
            swdVar.m(this);
            swdVar.j();
            swdVar.c = dxdVar;
        } else if (d != 65535) {
            swdVar.m(this);
            swdVar.c = izd.G0;
        } else {
            swdVar.l(this);
            swdVar.j();
            swdVar.c = dxdVar;
        }
    }
}
