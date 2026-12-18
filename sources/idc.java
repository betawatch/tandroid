// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum idc extends lfc {
    public idc() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (!qm1Var.m('-')) {
            vccVar.c = lfc.f;
        } else {
            vccVar.f('-');
            vccVar.a(lfc.Q);
        }
    }
}
