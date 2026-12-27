// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum nyd extends izd {
    public nyd() {
        super("BeforeDoctypeName", 51);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        jwd jwdVar = swdVar.m;
        boolean o = hn1Var.o();
        oyd oydVar = izd.t0;
        if (o) {
            jwdVar.s();
            swdVar.c = oydVar;
            return;
        }
        char d = hn1Var.d();
        if (d == 0) {
            swdVar.m(this);
            jwdVar.s();
            jwdVar.e.append((char) 65533);
            swdVar.c = oydVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                swdVar.l(this);
                jwdVar.s();
                swdVar.j();
                swdVar.c = izd.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            jwdVar.s();
            jwdVar.e.append(d);
            swdVar.c = oydVar;
        }
    }
}
