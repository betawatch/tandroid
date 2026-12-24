// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum o7c extends t9c {
    public o7c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = rl1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // t9c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char c;
        char i = rl1Var.i();
        if (i == 0) {
            d7cVar.m(this);
            d7cVar.f(rl1Var.d());
            return;
        }
        if (i == '&') {
            d7cVar.a(t9c.b);
            return;
        }
        if (i == '<') {
            d7cVar.a(t9c.h);
            return;
        }
        if (i == 65535) {
            d7cVar.g(new v6c());
            return;
        }
        rl1Var.b();
        int i2 = rl1Var.e;
        int i3 = rl1Var.c;
        char[] cArr = rl1Var.a;
        while (true) {
            int i4 = rl1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                rl1Var.e = i4 + 1;
            }
        }
        String str = "";
        d7cVar.h(str);
    }
}
