// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum cec extends lfc {
    public cec() {
        super("Rcdata", 2);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char i = qm1Var.i();
        if (i == 0) {
            vccVar.m(this);
            qm1Var.a();
            vccVar.f((char) 65533);
        } else {
            if (i == '&') {
                vccVar.a(lfc.d);
                return;
            }
            if (i == '<') {
                vccVar.a(lfc.s);
            } else if (i != 65535) {
                vccVar.h(qm1Var.g('&', '<', 0));
            } else {
                vccVar.g(new ncc());
            }
        }
    }
}
