// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum phc extends rhc {
    public phc() {
        super("TagOpen", 7);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        char i = on1Var.i();
        if (i == '!') {
            bfcVar.a(rhc.k0);
            return;
        }
        if (i == '/') {
            bfcVar.a(rhc.n);
            return;
        }
        if (i == '?') {
            bfcVar.a(rhc.j0);
            return;
        }
        if (on1Var.o()) {
            bfcVar.d(true);
            bfcVar.c = rhc.r;
        } else {
            bfcVar.m(this);
            bfcVar.f('<');
            bfcVar.c = rhc.a;
        }
    }
}
