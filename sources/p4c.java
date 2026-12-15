// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum p4c extends e7c {
    public p4c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = ul1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // e7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char c;
        ul1Var.b();
        int i = ul1Var.e;
        int i2 = ul1Var.c;
        char[] cArr = ul1Var.a;
        while (true) {
            int i3 = ul1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                ul1Var.e = i3 + 1;
            }
        }
        String str = "";
        o4cVar.i.y(str);
        char d = ul1Var.d();
        if (d == 0) {
            o4cVar.i.y(e7c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                o4cVar.c = e7c.f0;
                return;
            }
            z4c z4cVar = e7c.a;
            if (d == '>') {
                o4cVar.k();
                o4cVar.c = z4cVar;
                return;
            }
            if (d == 65535) {
                o4cVar.l(this);
                o4cVar.c = z4cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                i4c i4cVar = o4cVar.i;
                i4cVar.getClass();
                i4cVar.y(String.valueOf(d));
                return;
            }
        }
        o4cVar.c = e7c.X;
    }
}
