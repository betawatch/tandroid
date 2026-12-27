// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum hzd extends izd {
    public hzd() {
        super("EndTagOpen", 8);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        boolean j = hn1Var.j();
        dxd dxdVar = izd.a;
        if (j) {
            swdVar.l(this);
            swdVar.h("</");
            swdVar.c = dxdVar;
        } else if (hn1Var.o()) {
            swdVar.d(false);
            swdVar.c = izd.r;
        } else if (hn1Var.m('>')) {
            swdVar.m(this);
            swdVar.a(dxdVar);
        } else {
            swdVar.m(this);
            swdVar.a(izd.j0);
        }
    }
}
