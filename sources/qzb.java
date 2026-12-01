// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum qzb extends v1c {
    public qzb() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = wk1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // v1c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char c;
        char i = wk1Var.i();
        if (i == 0) {
            fzbVar.m(this);
            fzbVar.f(wk1Var.d());
            return;
        }
        if (i == '&') {
            fzbVar.a(v1c.b);
            return;
        }
        if (i == '<') {
            fzbVar.a(v1c.h);
            return;
        }
        if (i == 65535) {
            fzbVar.g(new xyb());
            return;
        }
        wk1Var.b();
        int i2 = wk1Var.e;
        int i3 = wk1Var.c;
        char[] cArr = wk1Var.a;
        while (true) {
            int i4 = wk1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                wk1Var.e = i4 + 1;
            }
        }
        String str = "";
        fzbVar.h(str);
    }
}
