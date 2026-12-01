// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum gzb extends v1c {
    public gzb() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = wk1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // v1c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char c;
        wk1Var.b();
        int i = wk1Var.e;
        int i2 = wk1Var.c;
        char[] cArr = wk1Var.a;
        while (true) {
            int i3 = wk1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                wk1Var.e = i3 + 1;
            }
        }
        String str = "";
        fzbVar.i.y(str);
        char d = wk1Var.d();
        if (d == 0) {
            fzbVar.i.y(v1c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                fzbVar.c = v1c.f0;
                return;
            }
            qzb qzbVar = v1c.a;
            if (d == '>') {
                fzbVar.k();
                fzbVar.c = qzbVar;
                return;
            }
            if (d == 65535) {
                fzbVar.l(this);
                fzbVar.c = qzbVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                azb azbVar = fzbVar.i;
                azbVar.getClass();
                azbVar.y(String.valueOf(d));
                return;
            }
        }
        fzbVar.c = v1c.X;
    }
}
