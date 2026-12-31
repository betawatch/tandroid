// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum n1f extends s3f {
    public n1f() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = fl1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // s3f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char c;
        char i = fl1Var.i();
        if (i == 0) {
            c1fVar.m(this);
            c1fVar.f(fl1Var.d());
            return;
        }
        if (i == '&') {
            c1fVar.a(s3f.b);
            return;
        }
        if (i == '<') {
            c1fVar.a(s3f.h);
            return;
        }
        if (i == 65535) {
            c1fVar.g(new u0f());
            return;
        }
        fl1Var.b();
        int i2 = fl1Var.e;
        int i3 = fl1Var.c;
        char[] cArr = fl1Var.a;
        while (true) {
            int i4 = fl1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                fl1Var.e = i4 + 1;
            }
        }
        String str = "";
        c1fVar.h(str);
    }
}
