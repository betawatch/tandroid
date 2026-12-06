// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum h2c extends m4c {
    public h2c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = pl1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // m4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char c;
        char i = pl1Var.i();
        if (i == 0) {
            w1cVar.m(this);
            w1cVar.f(pl1Var.d());
            return;
        }
        if (i == '&') {
            w1cVar.a(m4c.b);
            return;
        }
        if (i == '<') {
            w1cVar.a(m4c.h);
            return;
        }
        if (i == 65535) {
            w1cVar.g(new o1c());
            return;
        }
        pl1Var.b();
        int i2 = pl1Var.e;
        int i3 = pl1Var.c;
        char[] cArr = pl1Var.a;
        while (true) {
            int i4 = pl1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                pl1Var.e = i4 + 1;
            }
        }
        String str = "";
        w1cVar.h(str);
    }
}
