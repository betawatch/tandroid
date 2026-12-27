// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum dxd extends izd {
    public dxd() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = hn1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // izd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(swd swdVar, hn1 hn1Var) {
        char c;
        char i = hn1Var.i();
        if (i == 0) {
            swdVar.m(this);
            swdVar.f(hn1Var.d());
            return;
        }
        if (i == '&') {
            swdVar.a(izd.b);
            return;
        }
        if (i == '<') {
            swdVar.a(izd.h);
            return;
        }
        if (i == 65535) {
            swdVar.g(new kwd());
            return;
        }
        hn1Var.b();
        int i2 = hn1Var.e;
        int i3 = hn1Var.c;
        char[] cArr = hn1Var.a;
        while (true) {
            int i4 = hn1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                hn1Var.e = i4 + 1;
            }
        }
        String str = "";
        swdVar.h(str);
    }
}
