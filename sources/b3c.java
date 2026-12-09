// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum b3c extends g5c {
    public b3c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = ul1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // g5c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char c;
        char i = ul1Var.i();
        if (i == 0) {
            q2cVar.m(this);
            q2cVar.f(ul1Var.d());
            return;
        }
        if (i == '&') {
            q2cVar.a(g5c.b);
            return;
        }
        if (i == '<') {
            q2cVar.a(g5c.h);
            return;
        }
        if (i == 65535) {
            q2cVar.g(new i2c());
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
        q2cVar.h(str);
    }
}
