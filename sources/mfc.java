// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum mfc extends rhc {
    public mfc() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = on1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // rhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(bfc bfcVar, on1 on1Var) {
        char c;
        char i = on1Var.i();
        if (i == 0) {
            bfcVar.m(this);
            bfcVar.f(on1Var.d());
            return;
        }
        if (i == '&') {
            bfcVar.a(rhc.b);
            return;
        }
        if (i == '<') {
            bfcVar.a(rhc.h);
            return;
        }
        if (i == 65535) {
            bfcVar.g(new tec());
            return;
        }
        on1Var.b();
        int i2 = on1Var.e;
        int i3 = on1Var.c;
        char[] cArr = on1Var.a;
        while (true) {
            int i4 = on1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                on1Var.e = i4 + 1;
            }
        }
        String str = "";
        bfcVar.h(str);
    }
}
