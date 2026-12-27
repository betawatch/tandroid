// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum syd extends izd {
    public syd() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        jwd jwdVar = swdVar.m;
        char d = hn1Var.d();
        if (d == 0) {
            swdVar.m(this);
            jwdVar.f.append((char) 65533);
            return;
        }
        if (d == '\"') {
            swdVar.c = izd.z0;
            return;
        }
        dxd dxdVar = izd.a;
        if (d == '>') {
            swdVar.m(this);
            swdVar.j();
            swdVar.c = dxdVar;
        } else {
            if (d != 65535) {
                jwdVar.f.append(d);
                return;
            }
            swdVar.l(this);
            swdVar.j();
            swdVar.c = dxdVar;
        }
    }
}
