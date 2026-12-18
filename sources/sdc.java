// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum sdc extends lfc {
    public sdc() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        qdc qdcVar = lfc.V;
        if (d == 0) {
            vccVar.m(this);
            vccVar.f((char) 65533);
            vccVar.c = qdcVar;
        } else if (d == '-') {
            vccVar.f(d);
            vccVar.c = lfc.X;
        } else if (d == '<') {
            vccVar.f(d);
            vccVar.c = lfc.Y;
        } else if (d != 65535) {
            vccVar.f(d);
            vccVar.c = qdcVar;
        } else {
            vccVar.l(this);
            vccVar.c = lfc.a;
        }
    }
}
