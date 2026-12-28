// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum qpe extends vre {
    public qpe() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = xl1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // vre
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char c;
        char i = xl1Var.i();
        if (i == 0) {
            fpeVar.m(this);
            fpeVar.f(xl1Var.d());
            return;
        }
        if (i == '&') {
            fpeVar.a(vre.b);
            return;
        }
        if (i == '<') {
            fpeVar.a(vre.h);
            return;
        }
        if (i == 65535) {
            fpeVar.g(new xoe());
            return;
        }
        xl1Var.b();
        int i2 = xl1Var.e;
        int i3 = xl1Var.c;
        char[] cArr = xl1Var.a;
        while (true) {
            int i4 = xl1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                xl1Var.e = i4 + 1;
            }
        }
        String str = "";
        fpeVar.h(str);
    }
}
