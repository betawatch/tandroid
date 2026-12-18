// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum tec extends lfc {
    public tec() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            vccVar.c = lfc.w0;
            return;
        }
        if (d == '\"') {
            vccVar.m(this);
            vccVar.c = lfc.x0;
            return;
        }
        if (d == '\'') {
            vccVar.m(this);
            vccVar.c = lfc.y0;
            return;
        }
        gdc gdcVar = lfc.a;
        if (d == '>') {
            vccVar.m(this);
            vccVar.j();
            vccVar.c = gdcVar;
        } else if (d != 65535) {
            vccVar.m(this);
            vccVar.c = lfc.G0;
        } else {
            vccVar.l(this);
            vccVar.j();
            vccVar.c = gdcVar;
        }
    }
}
