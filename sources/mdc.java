// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum mdc extends lfc {
    public mdc() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.o()) {
            vccVar.e();
            vccVar.h.append(qm1Var.i());
            vccVar.h("<" + qm1Var.i());
            vccVar.a(lfc.U);
            return;
        }
        if (qm1Var.m('/')) {
            vccVar.e();
            vccVar.a(lfc.S);
        } else {
            vccVar.f('<');
            vccVar.c = lfc.O;
        }
    }
}
