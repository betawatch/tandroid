// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum l4c extends a7c {
    public l4c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = ul1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // a7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(k4c k4cVar, ul1 ul1Var) {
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
        k4cVar.i.y(str);
        char d = ul1Var.d();
        if (d == 0) {
            k4cVar.i.y(a7c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                k4cVar.c = a7c.f0;
                return;
            }
            v4c v4cVar = a7c.a;
            if (d == '>') {
                k4cVar.k();
                k4cVar.c = v4cVar;
                return;
            }
            if (d == 65535) {
                k4cVar.l(this);
                k4cVar.c = v4cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                e4c e4cVar = k4cVar.i;
                e4cVar.getClass();
                e4cVar.y(String.valueOf(d));
                return;
            }
        }
        k4cVar.c = a7c.X;
    }
}
