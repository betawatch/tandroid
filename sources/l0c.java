// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum l0c extends q2c {
    public l0c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = kl1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // q2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char c;
        char i = kl1Var.i();
        if (i == 0) {
            a0cVar.m(this);
            a0cVar.f(kl1Var.d());
            return;
        }
        if (i == '&') {
            a0cVar.a(q2c.b);
            return;
        }
        if (i == '<') {
            a0cVar.a(q2c.h);
            return;
        }
        if (i == 65535) {
            a0cVar.g(new rzb());
            return;
        }
        kl1Var.b();
        int i2 = kl1Var.e;
        int i3 = kl1Var.c;
        char[] cArr = kl1Var.a;
        while (true) {
            int i4 = kl1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                kl1Var.e = i4 + 1;
            }
        }
        String str = "";
        a0cVar.h(str);
    }
}
