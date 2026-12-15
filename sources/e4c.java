// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum e4c extends t6c {
    public e4c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = ul1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // t6c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(d4c d4cVar, ul1 ul1Var) {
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
        d4cVar.i.y(str);
        char d = ul1Var.d();
        if (d == 0) {
            d4cVar.i.y(t6c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                d4cVar.c = t6c.f0;
                return;
            }
            o4c o4cVar = t6c.a;
            if (d == '>') {
                d4cVar.k();
                d4cVar.c = o4cVar;
                return;
            }
            if (d == 65535) {
                d4cVar.l(this);
                d4cVar.c = o4cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                x3c x3cVar = d4cVar.i;
                x3cVar.getClass();
                x3cVar.y(String.valueOf(d));
                return;
            }
        }
        d4cVar.c = t6c.X;
    }
}
