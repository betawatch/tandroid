// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum fec extends lfc {
    public fec() {
        super("SelfClosingStartTag", 41);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        gdc gdcVar = lfc.a;
        if (d == '>') {
            vccVar.i.l = true;
            vccVar.k();
            vccVar.c = gdcVar;
        } else if (d == 65535) {
            vccVar.l(this);
            vccVar.c = gdcVar;
        } else {
            vccVar.m(this);
            qm1Var.q();
            vccVar.c = lfc.a0;
        }
    }
}
