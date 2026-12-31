// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum d1f extends s3f {
    public d1f() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = fl1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // s3f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char c;
        fl1Var.b();
        int i = fl1Var.e;
        int i2 = fl1Var.c;
        char[] cArr = fl1Var.a;
        while (true) {
            int i3 = fl1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                fl1Var.e = i3 + 1;
            }
        }
        String str = "";
        c1fVar.i.y(str);
        char d = fl1Var.d();
        if (d == 0) {
            c1fVar.i.y(s3f.M0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                c1fVar.c = s3f.i0;
                return;
            }
            n1f n1fVar = s3f.a;
            if (d == '>') {
                c1fVar.k();
                c1fVar.c = n1fVar;
                return;
            }
            if (d == 65535) {
                c1fVar.l(this);
                c1fVar.c = n1fVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                x0f x0fVar = c1fVar.i;
                x0fVar.getClass();
                x0fVar.y(String.valueOf(d));
                return;
            }
        }
        c1fVar.c = s3f.a0;
    }
}
