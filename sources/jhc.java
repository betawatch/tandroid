// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum jhc extends rhc {
    public jhc() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        sec secVar = bfcVar.m;
        char d = on1Var.d();
        if (d == 0) {
            bfcVar.m(this);
            secVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            bfcVar.c = rhc.F0;
            return;
        }
        mfc mfcVar = rhc.a;
        if (d == '>') {
            bfcVar.m(this);
            bfcVar.j();
            bfcVar.c = mfcVar;
        } else {
            if (d != 65535) {
                secVar.g.append(d);
                return;
            }
            bfcVar.l(this);
            bfcVar.j();
            bfcVar.c = mfcVar;
        }
    }
}
