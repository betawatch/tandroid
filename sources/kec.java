// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum kec extends lfc {
    public kec() {
        super("Comment", 46);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        lcc lccVar = vccVar.n;
        char i = qm1Var.i();
        if (i == 0) {
            vccVar.m(this);
            qm1Var.a();
            lccVar.e.append((char) 65533);
        } else if (i == '-') {
            vccVar.a(lfc.o0);
        } else {
            if (i != 65535) {
                lccVar.e.append(qm1Var.g('-', 0));
                return;
            }
            vccVar.l(this);
            vccVar.i();
            vccVar.c = lfc.a;
        }
    }
}
