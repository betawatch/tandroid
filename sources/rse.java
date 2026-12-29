// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum rse extends wue {
    public rse() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = yl1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // wue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(gse gseVar, yl1 yl1Var) {
        char c;
        char i = yl1Var.i();
        if (i == 0) {
            gseVar.m(this);
            gseVar.f(yl1Var.d());
            return;
        }
        if (i == '&') {
            gseVar.a(wue.b);
            return;
        }
        if (i == '<') {
            gseVar.a(wue.h);
            return;
        }
        if (i == 65535) {
            gseVar.g(new yre());
            return;
        }
        yl1Var.b();
        int i2 = yl1Var.e;
        int i3 = yl1Var.c;
        char[] cArr = yl1Var.a;
        while (true) {
            int i4 = yl1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                yl1Var.e = i4 + 1;
            }
        }
        String str = "";
        gseVar.h(str);
    }
}
