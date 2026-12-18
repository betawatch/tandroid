// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum ffc extends lfc {
    public ffc() {
        super("BogusDoctype", 65);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        gdc gdcVar = lfc.a;
        if (d == '>') {
            vccVar.j();
            vccVar.c = gdcVar;
        } else {
            if (d != 65535) {
                return;
            }
            vccVar.j();
            vccVar.c = gdcVar;
        }
    }
}
