// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum kfc extends lfc {
    public kfc() {
        super("EndTagOpen", 8);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        boolean j = qm1Var.j();
        gdc gdcVar = lfc.a;
        if (j) {
            vccVar.l(this);
            vccVar.h("</");
            vccVar.c = gdcVar;
        } else if (qm1Var.o()) {
            vccVar.d(false);
            vccVar.c = lfc.r;
        } else if (qm1Var.m('>')) {
            vccVar.m(this);
            vccVar.a(gdcVar);
        } else {
            vccVar.m(this);
            vccVar.a(lfc.j0);
        }
    }
}
