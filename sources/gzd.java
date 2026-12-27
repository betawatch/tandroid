// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum gzd extends izd {
    public gzd() {
        super("TagOpen", 7);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char i = hn1Var.i();
        if (i == '!') {
            swdVar.a(izd.k0);
            return;
        }
        if (i == '/') {
            swdVar.a(izd.n);
            return;
        }
        if (i == '?') {
            swdVar.a(izd.j0);
            return;
        }
        if (hn1Var.o()) {
            swdVar.d(true);
            swdVar.c = izd.r;
        } else {
            swdVar.m(this);
            swdVar.f('<');
            swdVar.c = izd.a;
        }
    }
}
