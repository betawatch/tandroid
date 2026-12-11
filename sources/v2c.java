// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum v2c extends a5c {
    public v2c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = rl1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // a5c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char c;
        char i = rl1Var.i();
        if (i == 0) {
            k2cVar.m(this);
            k2cVar.f(rl1Var.d());
            return;
        }
        if (i == '&') {
            k2cVar.a(a5c.b);
            return;
        }
        if (i == '<') {
            k2cVar.a(a5c.h);
            return;
        }
        if (i == 65535) {
            k2cVar.g(new c2c());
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
        k2cVar.h(str);
    }
}
