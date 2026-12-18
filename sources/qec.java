// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum qec extends lfc {
    public qec() {
        super("BeforeDoctypeName", 51);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        mcc mccVar = vccVar.m;
        boolean o = qm1Var.o();
        rec recVar = lfc.t0;
        if (o) {
            mccVar.s();
            vccVar.c = recVar;
            return;
        }
        char d = qm1Var.d();
        if (d == 0) {
            vccVar.m(this);
            mccVar.s();
            mccVar.e.append((char) 65533);
            vccVar.c = recVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                vccVar.l(this);
                mccVar.s();
                vccVar.j();
                vccVar.c = lfc.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            mccVar.s();
            mccVar.e.append(d);
            vccVar.c = recVar;
        }
    }
}
