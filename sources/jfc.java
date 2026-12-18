// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum jfc extends lfc {
    public jfc() {
        super("TagOpen", 7);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        char i = qm1Var.i();
        if (i == '!') {
            vccVar.a(lfc.k0);
            return;
        }
        if (i == '/') {
            vccVar.a(lfc.n);
            return;
        }
        if (i == '?') {
            vccVar.a(lfc.j0);
            return;
        }
        if (qm1Var.o()) {
            vccVar.d(true);
            vccVar.c = lfc.r;
        } else {
            vccVar.m(this);
            vccVar.f('<');
            vccVar.c = lfc.a;
        }
    }
}
