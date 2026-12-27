// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum fyd extends u0e {
    public fyd() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = in1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // u0e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(eyd eydVar, in1 in1Var) {
        char c;
        in1Var.b();
        int i = in1Var.e;
        int i2 = in1Var.c;
        char[] cArr = in1Var.a;
        while (true) {
            int i3 = in1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                in1Var.e = i3 + 1;
            }
        }
        String str = "";
        eydVar.i.y(str);
        char d = in1Var.d();
        if (d == 0) {
            eydVar.i.y(u0e.M0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                eydVar.c = u0e.i0;
                return;
            }
            pyd pydVar = u0e.a;
            if (d == '>') {
                eydVar.k();
                eydVar.c = pydVar;
                return;
            }
            if (d == 65535) {
                eydVar.l(this);
                eydVar.c = pydVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                zxd zxdVar = eydVar.i;
                zxdVar.getClass();
                zxdVar.y(String.valueOf(d));
                return;
            }
        }
        eydVar.c = u0e.a0;
    }
}
