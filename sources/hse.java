// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum hse extends wue {
    public hse() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = yl1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // wue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(gse gseVar, yl1 yl1Var) {
        char c;
        yl1Var.b();
        int i = yl1Var.e;
        int i2 = yl1Var.c;
        char[] cArr = yl1Var.a;
        while (true) {
            int i3 = yl1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                yl1Var.e = i3 + 1;
            }
        }
        String str = "";
        gseVar.i.y(str);
        char d = yl1Var.d();
        if (d == 0) {
            gseVar.i.y(wue.M0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                gseVar.c = wue.i0;
                return;
            }
            rse rseVar = wue.a;
            if (d == '>') {
                gseVar.k();
                gseVar.c = rseVar;
                return;
            }
            if (d == 65535) {
                gseVar.l(this);
                gseVar.c = rseVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                bse bseVar = gseVar.i;
                bseVar.getClass();
                bseVar.y(String.valueOf(d));
                return;
            }
        }
        gseVar.c = wue.a0;
    }
}
