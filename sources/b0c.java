// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum b0c extends q2c {
    public b0c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = kl1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // q2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char c;
        kl1Var.b();
        int i = kl1Var.e;
        int i2 = kl1Var.c;
        char[] cArr = kl1Var.a;
        while (true) {
            int i3 = kl1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                kl1Var.e = i3 + 1;
            }
        }
        String str = "";
        a0cVar.i.y(str);
        char d = kl1Var.d();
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
                uzb uzbVar = a0cVar.i;
                uzbVar.getClass();
                uzbVar.y(String.valueOf(d));
                return;
            }
        }
        a0cVar.c = q2c.X;
    }
}
