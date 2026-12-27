// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum pyd extends izd {
    public pyd() {
        super("AfterDoctypeName", 53);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        boolean j = hn1Var.j();
        dxd dxdVar = izd.a;
        if (j) {
            swdVar.l(this);
            swdVar.j();
            swdVar.c = dxdVar;
            return;
        }
        if (hn1Var.n('\t', '\n', '\r', '\f', ' ')) {
            hn1Var.a();
            return;
        }
        if (hn1Var.m('>')) {
            swdVar.j();
            swdVar.a(dxdVar);
        } else if (hn1Var.l("PUBLIC")) {
            swdVar.c = izd.v0;
        } else if (hn1Var.l("SYSTEM")) {
            swdVar.c = izd.B0;
        } else {
            swdVar.m(this);
            swdVar.a(izd.G0);
        }
    }
}
