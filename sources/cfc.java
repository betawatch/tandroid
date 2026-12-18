// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum cfc extends lfc {
    public cfc() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        mcc mccVar = vccVar.m;
        char d = qm1Var.d();
        if (d == 0) {
            vccVar.m(this);
            mccVar.g.append((char) 65533);
            return;
        }
        if (d == '\"') {
            vccVar.c = lfc.F0;
            return;
        }
        gdc gdcVar = lfc.a;
        if (d == '>') {
            vccVar.m(this);
            vccVar.j();
            vccVar.c = gdcVar;
        } else {
            if (d != 65535) {
                mccVar.g.append(d);
                return;
            }
            vccVar.l(this);
            vccVar.j();
            vccVar.c = gdcVar;
        }
    }
}
