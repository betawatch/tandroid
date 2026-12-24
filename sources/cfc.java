// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum cfc extends rhc {
    public cfc() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = on1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // rhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(bfc bfcVar, on1 on1Var) {
        char c;
        on1Var.b();
        int i = on1Var.e;
        int i2 = on1Var.c;
        char[] cArr = on1Var.a;
        while (true) {
            int i3 = on1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                on1Var.e = i3 + 1;
            }
        }
        String str = "";
        bfcVar.i.y(str);
        char d = on1Var.d();
        if (d == 0) {
            bfcVar.i.y(rhc.M0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                bfcVar.c = rhc.i0;
                return;
            }
            mfc mfcVar = rhc.a;
            if (d == '>') {
                bfcVar.k();
                bfcVar.c = mfcVar;
                return;
            }
            if (d == 65535) {
                bfcVar.l(this);
                bfcVar.c = mfcVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                wec wecVar = bfcVar.i;
                wecVar.getClass();
                wecVar.y(String.valueOf(d));
                return;
            }
        }
        bfcVar.c = rhc.a0;
    }
}
