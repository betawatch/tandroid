// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum nxb extends szb {
    public nxb() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = il1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // szb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(cxb cxbVar, il1 il1Var) {
        char c;
        char i = il1Var.i();
        if (i == 0) {
            cxbVar.m(this);
            cxbVar.f(il1Var.d());
            return;
        }
        if (i == '&') {
            cxbVar.a(szb.b);
            return;
        }
        if (i == '<') {
            cxbVar.a(szb.h);
            return;
        }
        if (i == 65535) {
            cxbVar.g(new uwb());
            return;
        }
        il1Var.b();
        int i2 = il1Var.e;
        int i3 = il1Var.c;
        char[] cArr = il1Var.a;
        while (true) {
            int i4 = il1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                il1Var.e = i4 + 1;
            }
        }
        String str = "";
        cxbVar.h(str);
    }
}
