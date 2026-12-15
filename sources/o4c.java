// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum o4c extends t6c {
    public o4c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = ul1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // t6c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char c;
        char i = ul1Var.i();
        if (i == 0) {
            d4cVar.m(this);
            d4cVar.f(ul1Var.d());
            return;
        }
        if (i == '&') {
            d4cVar.a(t6c.b);
            return;
        }
        if (i == '<') {
            d4cVar.a(t6c.h);
            return;
        }
        if (i == 65535) {
            d4cVar.g(new u3c());
            return;
        }
        ul1Var.b();
        int i2 = ul1Var.e;
        int i3 = ul1Var.c;
        char[] cArr = ul1Var.a;
        while (true) {
            int i4 = ul1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                ul1Var.e = i4 + 1;
            }
        }
        String str = "";
        d4cVar.h(str);
    }
}
