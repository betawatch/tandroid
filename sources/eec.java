// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum eec extends lfc {
    public eec() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        wdc wdcVar = lfc.a0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            vccVar.c = wdcVar;
            return;
        }
        if (d == '/') {
            vccVar.c = lfc.i0;
            return;
        }
        gdc gdcVar = lfc.a;
        if (d == '>') {
            vccVar.k();
            vccVar.c = gdcVar;
        } else if (d == 65535) {
            vccVar.l(this);
            vccVar.c = gdcVar;
        } else {
            vccVar.m(this);
            qm1Var.q();
            vccVar.c = wdcVar;
        }
    }
}
