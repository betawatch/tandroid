// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum ayb extends p0c {
    public ayb() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = kk1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // p0c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(zxb zxbVar, kk1 kk1Var) {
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
        zxbVar.i.y(str);
        char d = kk1Var.d();
        if (d == 0) {
            zxbVar.i.y(p0c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                zxbVar.c = p0c.f0;
                return;
            }
            kyb kybVar = p0c.a;
            if (d == '>') {
                zxbVar.k();
                zxbVar.c = kybVar;
                return;
            }
            if (d == 65535) {
                zxbVar.l(this);
                zxbVar.c = kybVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                uxb uxbVar = zxbVar.i;
                uxbVar.getClass();
                uxbVar.y(String.valueOf(d));
                return;
            }
        }
        zxbVar.c = p0c.X;
    }
}
