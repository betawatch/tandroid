// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum twd extends izd {
    public twd() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = hn1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // izd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(swd swdVar, hn1 hn1Var) {
        char c;
        hn1Var.b();
        int i = hn1Var.e;
        int i2 = hn1Var.c;
        char[] cArr = hn1Var.a;
        while (true) {
            int i3 = hn1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                hn1Var.e = i3 + 1;
            }
        }
        String str = "";
        swdVar.i.y(str);
        char d = hn1Var.d();
        if (d == 0) {
            swdVar.i.y(izd.M0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                swdVar.c = izd.i0;
                return;
            }
            dxd dxdVar = izd.a;
            if (d == '>') {
                swdVar.k();
                swdVar.c = dxdVar;
                return;
            }
            if (d == 65535) {
                swdVar.l(this);
                swdVar.c = dxdVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                nwd nwdVar = swdVar.i;
                nwdVar.getClass();
                nwdVar.y(String.valueOf(d));
                return;
            }
        }
        swdVar.c = izd.a0;
    }
}
