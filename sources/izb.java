// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum izb extends x1c {
    public izb() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = wk1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // x1c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(hzb hzbVar, wk1 wk1Var) {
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
        hzbVar.i.y(str);
        char d = wk1Var.d();
        if (d == 0) {
            hzbVar.i.y(x1c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                hzbVar.c = x1c.f0;
                return;
            }
            szb szbVar = x1c.a;
            if (d == '>') {
                hzbVar.k();
                hzbVar.c = szbVar;
                return;
            }
            if (d == 65535) {
                hzbVar.l(this);
                hzbVar.c = szbVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                czb czbVar = hzbVar.i;
                czbVar.getClass();
                czbVar.y(String.valueOf(d));
                return;
            }
        }
        hzbVar.c = x1c.X;
    }
}
