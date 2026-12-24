// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum sgc extends rhc {
    public sgc() {
        super("CommentEnd", 48);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        rec recVar = bfcVar.n;
        char d = on1Var.d();
        qgc qgcVar = rhc.n0;
        if (d == 0) {
            bfcVar.m(this);
            StringBuilder sb = recVar.e;
            sb.append("--");
            sb.append((char) 65533);
            bfcVar.c = qgcVar;
            return;
        }
        if (d == '!') {
            bfcVar.m(this);
            bfcVar.c = rhc.q0;
            return;
        }
        if (d == '-') {
            bfcVar.m(this);
            recVar.e.append('-');
            return;
        }
        mfc mfcVar = rhc.a;
        if (d == '>') {
            bfcVar.i();
            bfcVar.c = mfcVar;
        } else if (d == 65535) {
            bfcVar.l(this);
            bfcVar.i();
            bfcVar.c = mfcVar;
        } else {
            bfcVar.m(this);
            StringBuilder sb2 = recVar.e;
            sb2.append("--");
            sb2.append(d);
            bfcVar.c = qgcVar;
        }
    }
}
