// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum hyd extends izd {
    public hyd() {
        super("Comment", 46);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        iwd iwdVar = swdVar.n;
        char i = hn1Var.i();
        if (i == 0) {
            swdVar.m(this);
            hn1Var.a();
            iwdVar.e.append((char) 65533);
        } else if (i == '-') {
            swdVar.a(izd.o0);
        } else {
            if (i != 65535) {
                iwdVar.e.append(hn1Var.g('-', 0));
                return;
            }
            swdVar.l(this);
            swdVar.i();
            swdVar.c = izd.a;
        }
    }
}
