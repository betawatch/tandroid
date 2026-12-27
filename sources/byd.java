// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum byd extends izd {
    public byd() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char d = hn1Var.d();
        txd txdVar = izd.a0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            swdVar.c = txdVar;
            return;
        }
        if (d == '/') {
            swdVar.c = izd.i0;
            return;
        }
        dxd dxdVar = izd.a;
        if (d == '>') {
            swdVar.k();
            swdVar.c = dxdVar;
        } else if (d == 65535) {
            swdVar.l(this);
            swdVar.c = dxdVar;
        } else {
            swdVar.m(this);
            hn1Var.q();
            swdVar.c = txdVar;
        }
    }
}
