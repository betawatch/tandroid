// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum h1f extends w3f {
    public h1f() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = yk1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // w3f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char c;
        yk1Var.b();
        int i = yk1Var.e;
        int i2 = yk1Var.c;
        char[] cArr = yk1Var.a;
        while (true) {
            int i3 = yk1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                yk1Var.e = i3 + 1;
            }
        }
        String str = "";
        g1fVar.i.y(str);
        char d = yk1Var.d();
        if (d == 0) {
            g1fVar.i.y(w3f.M0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                g1fVar.c = w3f.i0;
                return;
            }
            r1f r1fVar = w3f.a;
            if (d == '>') {
                g1fVar.k();
                g1fVar.c = r1fVar;
                return;
            }
            if (d == 65535) {
                g1fVar.l(this);
                g1fVar.c = r1fVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                b1f b1fVar = g1fVar.i;
                b1fVar.getClass();
                b1fVar.y(String.valueOf(d));
                return;
            }
        }
        g1fVar.c = w3f.a0;
    }
}
