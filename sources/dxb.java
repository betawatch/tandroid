// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum dxb extends szb {
    public dxb() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = il1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // szb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(cxb cxbVar, il1 il1Var) {
        char c;
        il1Var.b();
        int i = il1Var.e;
        int i2 = il1Var.c;
        char[] cArr = il1Var.a;
        while (true) {
            int i3 = il1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                il1Var.e = i3 + 1;
            }
        }
        String str = "";
        cxbVar.i.y(str);
        char d = il1Var.d();
        if (d == 0) {
            cxbVar.i.y(szb.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                cxbVar.c = szb.f0;
                return;
            }
            nxb nxbVar = szb.a;
            if (d == '>') {
                cxbVar.k();
                cxbVar.c = nxbVar;
                return;
            }
            if (d == 65535) {
                cxbVar.l(this);
                cxbVar.c = nxbVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                xwb xwbVar = cxbVar.i;
                xwbVar.getClass();
                xwbVar.y(String.valueOf(d));
                return;
            }
        }
        cxbVar.c = szb.X;
    }
}
