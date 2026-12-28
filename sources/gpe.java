// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum gpe extends vre {
    public gpe() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = xl1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // vre
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char c;
        xl1Var.b();
        int i = xl1Var.e;
        int i2 = xl1Var.c;
        char[] cArr = xl1Var.a;
        while (true) {
            int i3 = xl1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                xl1Var.e = i3 + 1;
            }
        }
        String str = "";
        fpeVar.i.y(str);
        char d = xl1Var.d();
        if (d == 0) {
            fpeVar.i.y(vre.M0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                fpeVar.c = vre.i0;
                return;
            }
            qpe qpeVar = vre.a;
            if (d == '>') {
                fpeVar.k();
                fpeVar.c = qpeVar;
                return;
            }
            if (d == 65535) {
                fpeVar.l(this);
                fpeVar.c = qpeVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                ape apeVar = fpeVar.i;
                apeVar.getClass();
                apeVar.y(String.valueOf(d));
                return;
            }
        }
        fpeVar.c = vre.a0;
    }
}
