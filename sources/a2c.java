// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum a2c extends f4c {
    public a2c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = jl1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // f4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char c;
        char i = jl1Var.i();
        if (i == 0) {
            p1cVar.m(this);
            p1cVar.f(jl1Var.d());
            return;
        }
        if (i == '&') {
            p1cVar.a(f4c.b);
            return;
        }
        if (i == '<') {
            p1cVar.a(f4c.h);
            return;
        }
        if (i == 65535) {
            p1cVar.g(new h1c());
            return;
        }
        jl1Var.b();
        int i2 = jl1Var.e;
        int i3 = jl1Var.c;
        char[] cArr = jl1Var.a;
        while (true) {
            int i4 = jl1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                jl1Var.e = i4 + 1;
            }
        }
        String str = "";
        p1cVar.h(str);
    }
}
