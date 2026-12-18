// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum ndc extends lfc {
    public ndc() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (!qm1Var.o()) {
            vccVar.h("</");
            vccVar.c = lfc.O;
            return;
        }
        vccVar.d(false);
        qcc qccVar = vccVar.i;
        char i = qm1Var.i();
        qccVar.getClass();
        qccVar.y(String.valueOf(i));
        vccVar.h.append(qm1Var.i());
        vccVar.a(lfc.T);
    }
}
