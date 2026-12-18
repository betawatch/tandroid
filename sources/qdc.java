// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum qdc extends lfc {
    public qdc() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char i = qm1Var.i();
        if (i == 0) {
            vccVar.m(this);
            qm1Var.a();
            vccVar.f((char) 65533);
        } else if (i == '-') {
            vccVar.f(i);
            vccVar.a(lfc.W);
        } else if (i == '<') {
            vccVar.f(i);
            vccVar.a(lfc.Y);
        } else if (i != 65535) {
            vccVar.h(qm1Var.g('-', '<', 0));
        } else {
            vccVar.l(this);
            vccVar.c = lfc.a;
        }
    }
}
