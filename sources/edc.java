// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum edc extends lfc {
    public edc() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.o()) {
            vccVar.d(false);
            vccVar.c = lfc.L;
        } else {
            vccVar.h("</");
            vccVar.c = lfc.f;
        }
    }
}
