// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum bhc extends rhc {
    public bhc() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        sec secVar = bfcVar.m;
        char d = on1Var.d();
        if (d == 0) {
            bfcVar.m(this);
            secVar.f.append((char) 65533);
            return;
        }
        if (d == '\"') {
            bfcVar.c = rhc.z0;
            return;
        }
        mfc mfcVar = rhc.a;
        if (d == '>') {
            bfcVar.m(this);
            bfcVar.j();
            bfcVar.c = mfcVar;
        } else {
            if (d != 65535) {
                secVar.f.append(d);
                return;
            }
            bfcVar.l(this);
            bfcVar.j();
            bfcVar.c = mfcVar;
        }
    }
}
