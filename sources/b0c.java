// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum b0c extends q2c {
    public b0c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = jl1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // q2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char c;
        jl1Var.b();
        int i = jl1Var.e;
        int i2 = jl1Var.c;
        char[] cArr = jl1Var.a;
        while (true) {
            int i3 = jl1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                jl1Var.e = i3 + 1;
            }
        }
        String str = "";
        a0cVar.i.y(str);
        char d = jl1Var.d();
        if (d == 0) {
            a0cVar.i.y(q2c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                a0cVar.c = q2c.f0;
                return;
            }
            l0c l0cVar = q2c.a;
            if (d == '>') {
                a0cVar.k();
                a0cVar.c = l0cVar;
                return;
            }
            if (d == 65535) {
                a0cVar.l(this);
                a0cVar.c = l0cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                vzb vzbVar = a0cVar.i;
                vzbVar.getClass();
                vzbVar.y(String.valueOf(d));
                return;
            }
        }
        a0cVar.c = q2c.X;
    }
}
