// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum l2c extends a5c {
    public l2c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = rl1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // a5c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char c;
        rl1Var.b();
        int i = rl1Var.e;
        int i2 = rl1Var.c;
        char[] cArr = rl1Var.a;
        while (true) {
            int i3 = rl1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                rl1Var.e = i3 + 1;
            }
        }
        String str = "";
        k2cVar.i.y(str);
        char d = rl1Var.d();
        if (d == 0) {
            k2cVar.i.y(a5c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                k2cVar.c = a5c.f0;
                return;
            }
            v2c v2cVar = a5c.a;
            if (d == '>') {
                k2cVar.k();
                k2cVar.c = v2cVar;
                return;
            }
            if (d == 65535) {
                k2cVar.l(this);
                k2cVar.c = v2cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                f2c f2cVar = k2cVar.i;
                f2cVar.getClass();
                f2cVar.y(String.valueOf(d));
                return;
            }
        }
        k2cVar.c = a5c.X;
    }
}
