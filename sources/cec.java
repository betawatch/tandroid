// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum cec extends hgc {
    public cec() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = mn1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // hgc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char c;
        char i = mn1Var.i();
        if (i == 0) {
            rdcVar.m(this);
            rdcVar.f(mn1Var.d());
            return;
        }
        if (i == '&') {
            rdcVar.a(hgc.b);
            return;
        }
        if (i == '<') {
            rdcVar.a(hgc.h);
            return;
        }
        if (i == 65535) {
            rdcVar.g(new jdc());
            return;
        }
        mn1Var.b();
        int i2 = mn1Var.e;
        int i3 = mn1Var.c;
        char[] cArr = mn1Var.a;
        while (true) {
            int i4 = mn1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                mn1Var.e = i4 + 1;
            }
        }
        String str = "";
        rdcVar.h(str);
    }
}
