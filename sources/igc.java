// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum igc extends rhc {
    public igc() {
        super("Rcdata", 2);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        char i = on1Var.i();
        if (i == 0) {
            bfcVar.m(this);
            on1Var.a();
            bfcVar.f((char) 65533);
        } else {
            if (i == '&') {
                bfcVar.a(rhc.d);
                return;
            }
            if (i == '<') {
                bfcVar.a(rhc.s);
            } else if (i != 65535) {
                bfcVar.h(on1Var.g('&', '<', 0));
            } else {
                bfcVar.g(new tec());
            }
        }
    }
}
