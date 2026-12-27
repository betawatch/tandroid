// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum eyd extends izd {
    public eyd() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        if (hn1Var.k("--")) {
            swdVar.n.s();
            swdVar.c = izd.l0;
        } else if (hn1Var.l("DOCTYPE")) {
            swdVar.c = izd.r0;
        } else if (hn1Var.k("[CDATA[")) {
            swdVar.e();
            swdVar.c = izd.H0;
        } else {
            swdVar.m(this);
            swdVar.a(izd.j0);
        }
    }
}
