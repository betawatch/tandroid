// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum dxb extends izb {
    public dxb() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = kk1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // izb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(swb swbVar, kk1 kk1Var) {
        char c;
        char i = kk1Var.i();
        if (i == 0) {
            swbVar.m(this);
            swbVar.f(kk1Var.d());
            return;
        }
        if (i == '&') {
            swbVar.a(izb.b);
            return;
        }
        if (i == '<') {
            swbVar.a(izb.h);
            return;
        }
        if (i == 65535) {
            swbVar.g(new kwb());
            return;
        }
        kk1Var.b();
        int i2 = kk1Var.e;
        int i3 = kk1Var.c;
        char[] cArr = kk1Var.a;
        while (true) {
            int i4 = kk1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                kk1Var.e = i4 + 1;
            }
        }
        String str = "";
        swbVar.h(str);
    }
}
