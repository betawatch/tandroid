// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum azd extends izd {
    public azd() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        jwd jwdVar = swdVar.m;
        char d = hn1Var.d();
        if (d == 0) {
            swdVar.m(this);
            jwdVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            swdVar.c = izd.F0;
            return;
        }
        dxd dxdVar = izd.a;
        if (d == '>') {
            swdVar.m(this);
            swdVar.j();
            swdVar.c = dxdVar;
        } else {
            if (d != 65535) {
                jwdVar.g.append(d);
                return;
            }
            swdVar.l(this);
            swdVar.j();
            swdVar.c = dxdVar;
        }
    }
}
