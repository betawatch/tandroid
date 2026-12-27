// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum czd extends izd {
    public czd() {
        super("BogusDoctype", 65);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char d = hn1Var.d();
        dxd dxdVar = izd.a;
        if (d == '>') {
            swdVar.j();
            swdVar.c = dxdVar;
        } else {
            if (d != 65535) {
                return;
            }
            swdVar.j();
            swdVar.c = dxdVar;
        }
    }
}
