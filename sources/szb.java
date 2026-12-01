// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum szb extends x1c {
    public szb() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = wk1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // x1c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char c;
        char i = wk1Var.i();
        if (i == 0) {
            hzbVar.m(this);
            hzbVar.f(wk1Var.d());
            return;
        }
        if (i == '&') {
            hzbVar.a(x1c.b);
            return;
        }
        if (i == '<') {
            hzbVar.a(x1c.h);
            return;
        }
        if (i == 65535) {
            hzbVar.g(new zyb());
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
        hzbVar.h(str);
    }
}
