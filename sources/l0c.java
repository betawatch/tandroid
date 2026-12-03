// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum l0c extends q2c {
    public l0c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = jl1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // q2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char c;
        char i = jl1Var.i();
        if (i == 0) {
            a0cVar.m(this);
            a0cVar.f(jl1Var.d());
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
            a0cVar.g(new szb());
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
        a0cVar.h(str);
    }
}
