// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum sec extends lfc {
    public sec() {
        super("AfterDoctypeName", 53);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        boolean j = qm1Var.j();
        gdc gdcVar = lfc.a;
        if (j) {
            vccVar.l(this);
            vccVar.j();
            vccVar.c = gdcVar;
            return;
        }
        if (qm1Var.n('\t', '\n', '\r', '\f', ' ')) {
            qm1Var.a();
            return;
        }
        if (qm1Var.m('>')) {
            vccVar.j();
            vccVar.a(gdcVar);
        } else if (qm1Var.l("PUBLIC")) {
            vccVar.c = lfc.v0;
        } else if (qm1Var.l("SYSTEM")) {
            vccVar.c = lfc.B0;
        } else {
            vccVar.m(this);
            vccVar.a(lfc.G0);
        }
    }
}
