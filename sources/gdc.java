// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum gdc extends lfc {
    public gdc() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = qm1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // lfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(vcc vccVar, qm1 qm1Var) {
        char c;
        char i = qm1Var.i();
        if (i == 0) {
            vccVar.m(this);
            vccVar.f(qm1Var.d());
            return;
        }
        if (i == '&') {
            vccVar.a(lfc.b);
            return;
        }
        if (i == '<') {
            vccVar.a(lfc.h);
            return;
        }
        if (i == 65535) {
            vccVar.g(new ncc());
            return;
        }
        qm1Var.b();
        int i2 = qm1Var.e;
        int i3 = qm1Var.c;
        char[] cArr = qm1Var.a;
        while (true) {
            int i4 = qm1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                qm1Var.e = i4 + 1;
            }
        }
        String str = "";
        vccVar.h(str);
    }
}
