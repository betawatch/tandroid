// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum sdc extends hgc {
    public sdc() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = mn1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // hgc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char c;
        mn1Var.b();
        int i = mn1Var.e;
        int i2 = mn1Var.c;
        char[] cArr = mn1Var.a;
        while (true) {
            int i3 = mn1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                mn1Var.e = i3 + 1;
            }
        }
        String str = "";
        rdcVar.i.y(str);
        char d = mn1Var.d();
        if (d == 0) {
            rdcVar.i.y(hgc.M0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                rdcVar.c = hgc.i0;
                return;
            }
            cec cecVar = hgc.a;
            if (d == '>') {
                rdcVar.k();
                rdcVar.c = cecVar;
                return;
            }
            if (d == 65535) {
                rdcVar.l(this);
                rdcVar.c = cecVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                mdc mdcVar = rdcVar.i;
                mdcVar.getClass();
                mdcVar.y(String.valueOf(d));
                return;
            }
        }
        rdcVar.c = hgc.a0;
    }
}
