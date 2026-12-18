// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum ldc extends lfc {
    public ldc() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.j()) {
            vccVar.l(this);
            vccVar.c = lfc.a;
            return;
        }
        char d = qm1Var.d();
        jdc jdcVar = lfc.O;
        if (d == 0) {
            vccVar.m(this);
            vccVar.f((char) 65533);
            vccVar.c = jdcVar;
        } else {
            if (d == '-') {
                vccVar.f(d);
                return;
            }
            if (d == '<') {
                vccVar.c = lfc.R;
            } else if (d != '>') {
                vccVar.f(d);
                vccVar.c = jdcVar;
            } else {
                vccVar.f(d);
                vccVar.c = lfc.f;
            }
        }
    }
}
