// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum cyd extends izd {
    public cyd() {
        super("SelfClosingStartTag", 41);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char d = hn1Var.d();
        dxd dxdVar = izd.a;
        if (d == '>') {
            swdVar.i.l = true;
            swdVar.k();
            swdVar.c = dxdVar;
        } else if (d == 65535) {
            swdVar.l(this);
            swdVar.c = dxdVar;
        } else {
            swdVar.m(this);
            hn1Var.q();
            swdVar.c = izd.a0;
        }
    }
}
