// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum q1c extends f4c {
    public q1c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = jl1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // f4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(p1c p1cVar, jl1 jl1Var) {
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
        p1cVar.i.y(str);
        char d = jl1Var.d();
        if (d == 0) {
            p1cVar.i.y(f4c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                p1cVar.c = f4c.f0;
                return;
            }
            a2c a2cVar = f4c.a;
            if (d == '>') {
                p1cVar.k();
                p1cVar.c = a2cVar;
                return;
            }
            if (d == 65535) {
                p1cVar.l(this);
                p1cVar.c = a2cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                k1c k1cVar = p1cVar.i;
                k1cVar.getClass();
                k1cVar.y(String.valueOf(d));
                return;
            }
        }
        p1cVar.c = f4c.X;
    }
}
