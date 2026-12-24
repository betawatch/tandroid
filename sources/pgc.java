// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum pgc extends rhc {
    public pgc() {
        super("CommentStartDash", 45);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        rec recVar = bfcVar.n;
        char d = on1Var.d();
        qgc qgcVar = rhc.n0;
        if (d == 0) {
            bfcVar.m(this);
            recVar.e.append((char) 65533);
            bfcVar.c = qgcVar;
            return;
        }
        if (d == '-') {
            bfcVar.c = rhc.m0;
            return;
        }
        mfc mfcVar = rhc.a;
        if (d == '>') {
            bfcVar.m(this);
            bfcVar.i();
            bfcVar.c = mfcVar;
        } else if (d != 65535) {
            recVar.e.append(d);
            bfcVar.c = qgcVar;
        } else {
            bfcVar.l(this);
            bfcVar.i();
            bfcVar.c = mfcVar;
        }
    }
}
