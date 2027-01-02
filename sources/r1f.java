// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum r1f extends w3f {
    public r1f() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = yk1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // w3f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char c;
        char i = yk1Var.i();
        if (i == 0) {
            g1fVar.m(this);
            g1fVar.f(yk1Var.d());
            return;
        }
        if (i == '&') {
            g1fVar.a(w3f.b);
            return;
        }
        if (i == '<') {
            g1fVar.a(w3f.h);
            return;
        }
        if (i == 65535) {
            g1fVar.g(new y0f());
            return;
        }
        yk1Var.b();
        int i2 = yk1Var.e;
        int i3 = yk1Var.c;
        char[] cArr = yk1Var.a;
        while (true) {
            int i4 = yk1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                yk1Var.e = i4 + 1;
            }
        }
        String str = "";
        g1fVar.h(str);
    }
}
