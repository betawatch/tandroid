// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum n4c extends c7c {
    public n4c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = ul1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // c7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(m4c m4cVar, ul1 ul1Var) {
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
        m4cVar.i.y(str);
        char d = ul1Var.d();
        if (d == 0) {
            m4cVar.i.y(c7c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                m4cVar.c = c7c.f0;
                return;
            }
            x4c x4cVar = c7c.a;
            if (d == '>') {
                m4cVar.k();
                m4cVar.c = x4cVar;
                return;
            }
            if (d == 65535) {
                m4cVar.l(this);
                m4cVar.c = x4cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                g4c g4cVar = m4cVar.i;
                g4cVar.getClass();
                g4cVar.y(String.valueOf(d));
                return;
            }
        }
        m4cVar.c = c7c.X;
    }
}
