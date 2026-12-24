// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum qgc extends rhc {
    public qgc() {
        super("Comment", 46);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        rec recVar = bfcVar.n;
        char i = on1Var.i();
        if (i == 0) {
            bfcVar.m(this);
            on1Var.a();
            recVar.e.append((char) 65533);
        } else if (i == '-') {
            bfcVar.a(rhc.o0);
        } else {
            if (i != 65535) {
                recVar.e.append(on1Var.g('-', 0));
                return;
            }
            bfcVar.l(this);
            bfcVar.i();
            bfcVar.c = rhc.a;
        }
    }
}
