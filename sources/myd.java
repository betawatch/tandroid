// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum myd extends izd {
    public myd() {
        super("Doctype", 50);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char d = hn1Var.d();
        nyd nydVar = izd.s0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            swdVar.c = nydVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                swdVar.m(this);
                swdVar.c = nydVar;
                return;
            }
            swdVar.l(this);
        }
        swdVar.m(this);
        swdVar.m.s();
        swdVar.j();
        swdVar.c = izd.a;
    }
}
