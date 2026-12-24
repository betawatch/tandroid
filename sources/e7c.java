// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum e7c extends t9c {
    public e7c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = rl1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // t9c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(d7c d7cVar, rl1 rl1Var) {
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
        d7cVar.i.y(str);
        char d = rl1Var.d();
        if (d == 0) {
            d7cVar.i.y(t9c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                d7cVar.c = t9c.f0;
                return;
            }
            o7c o7cVar = t9c.a;
            if (d == '>') {
                d7cVar.k();
                d7cVar.c = o7cVar;
                return;
            }
            if (d == 65535) {
                d7cVar.l(this);
                d7cVar.c = o7cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                y6c y6cVar = d7cVar.i;
                y6cVar.getClass();
                y6cVar.y(String.valueOf(d));
                return;
            }
        }
        d7cVar.c = t9c.X;
    }
}
