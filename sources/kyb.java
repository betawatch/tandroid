// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum kyb extends p0c {
    public kyb() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = kk1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // p0c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char c;
        char i = kk1Var.i();
        if (i == 0) {
            zxbVar.m(this);
            zxbVar.f(kk1Var.d());
            return;
        }
        if (i == '&') {
            zxbVar.a(p0c.b);
            return;
        }
        if (i == '<') {
            zxbVar.a(p0c.h);
            return;
        }
        if (i == 65535) {
            zxbVar.g(new rxb());
            return;
        }
        kk1Var.b();
        int i2 = kk1Var.e;
        int i3 = kk1Var.c;
        char[] cArr = kk1Var.a;
        while (true) {
            int i4 = kk1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                kk1Var.e = i4 + 1;
            }
        }
        String str = "";
        zxbVar.h(str);
    }
}
