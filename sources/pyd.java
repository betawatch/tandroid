// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum pyd extends u0e {
    public pyd() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = in1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // u0e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(eyd eydVar, in1 in1Var) {
        char c;
        char i = in1Var.i();
        if (i == 0) {
            eydVar.m(this);
            eydVar.f(in1Var.d());
            return;
        }
        if (i == '&') {
            eydVar.a(u0e.b);
            return;
        }
        if (i == '<') {
            eydVar.a(u0e.h);
            return;
        }
        if (i == 65535) {
            eydVar.g(new wxd());
            return;
        }
        in1Var.b();
        int i2 = in1Var.e;
        int i3 = in1Var.c;
        char[] cArr = in1Var.a;
        while (true) {
            int i4 = in1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                in1Var.e = i4 + 1;
            }
        }
        String str = "";
        eydVar.h(str);
    }
}
