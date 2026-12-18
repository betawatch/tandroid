// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum rec extends lfc {
    public rec() {
        super("DoctypeName", 52);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        mcc mccVar = vccVar.m;
        if (qm1Var.o()) {
            mccVar.e.append(qm1Var.e());
            return;
        }
        char d = qm1Var.d();
        if (d == 0) {
            vccVar.m(this);
            mccVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            gdc gdcVar = lfc.a;
            if (d == '>') {
                vccVar.j();
                vccVar.c = gdcVar;
                return;
            } else if (d == 65535) {
                vccVar.l(this);
                vccVar.j();
                vccVar.c = gdcVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                mccVar.e.append(d);
                return;
            }
        }
        vccVar.c = lfc.u0;
    }
}
