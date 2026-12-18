// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum pec extends lfc {
    public pec() {
        super("Doctype", 50);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        qec qecVar = lfc.s0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            vccVar.c = qecVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                vccVar.m(this);
                vccVar.c = qecVar;
                return;
            }
            vccVar.l(this);
        }
        vccVar.m(this);
        vccVar.m.s();
        vccVar.j();
        vccVar.c = lfc.a;
    }
}
