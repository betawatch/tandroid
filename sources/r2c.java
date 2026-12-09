// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum r2c extends g5c {
    public r2c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = ul1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // g5c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char c;
        ul1Var.b();
        int i = ul1Var.e;
        int i2 = ul1Var.c;
        char[] cArr = ul1Var.a;
        while (true) {
            int i3 = ul1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                ul1Var.e = i3 + 1;
            }
        }
        String str = "";
        q2cVar.i.y(str);
        char d = ul1Var.d();
        if (d == 0) {
            q2cVar.i.y(g5c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                q2cVar.c = g5c.f0;
                return;
            }
            b3c b3cVar = g5c.a;
            if (d == '>') {
                q2cVar.k();
                q2cVar.c = b3cVar;
                return;
            }
            if (d == 65535) {
                q2cVar.l(this);
                q2cVar.c = b3cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                l2c l2cVar = q2cVar.i;
                l2cVar.getClass();
                l2cVar.y(String.valueOf(d));
                return;
            }
        }
        q2cVar.c = g5c.X;
    }
}
