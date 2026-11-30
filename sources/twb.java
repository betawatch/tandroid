// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum twb extends izb {
    public twb() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = kk1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // izb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(swb swbVar, kk1 kk1Var) {
        char c;
        kk1Var.b();
        int i = kk1Var.e;
        int i2 = kk1Var.c;
        char[] cArr = kk1Var.a;
        while (true) {
            int i3 = kk1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                kk1Var.e = i3 + 1;
            }
        }
        String str = "";
        swbVar.i.y(str);
        char d = kk1Var.d();
        if (d == 0) {
            swbVar.i.y(izb.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                swbVar.c = izb.f0;
                return;
            }
            dxb dxbVar = izb.a;
            if (d == '>') {
                swbVar.k();
                swbVar.c = dxbVar;
                return;
            }
            if (d == 65535) {
                swbVar.l(this);
                swbVar.c = dxbVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                nwb nwbVar = swbVar.i;
                nwbVar.getClass();
                nwbVar.y(String.valueOf(d));
                return;
            }
        }
        swbVar.c = izb.X;
    }
}
