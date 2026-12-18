// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum ddc extends lfc {
    public ddc() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        if (d == '!') {
            vccVar.h("<!");
            vccVar.c = lfc.M;
        } else if (d == '/') {
            vccVar.e();
            vccVar.c = lfc.K;
        } else {
            vccVar.h("<");
            qm1Var.q();
            vccVar.c = lfc.f;
        }
    }
}
