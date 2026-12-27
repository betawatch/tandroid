// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum oyd extends izd {
    public oyd() {
        super("DoctypeName", 52);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        jwd jwdVar = swdVar.m;
        if (hn1Var.o()) {
            jwdVar.e.append(hn1Var.e());
            return;
        }
        char d = hn1Var.d();
        if (d == 0) {
            swdVar.m(this);
            jwdVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            dxd dxdVar = izd.a;
            if (d == '>') {
                swdVar.j();
                swdVar.c = dxdVar;
                return;
            } else if (d == 65535) {
                swdVar.l(this);
                swdVar.j();
                swdVar.c = dxdVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                jwdVar.e.append(d);
                return;
            }
        }
        swdVar.c = izd.u0;
    }
}
