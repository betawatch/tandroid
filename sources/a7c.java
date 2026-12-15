// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum a7c extends c7c {
    public a7c() {
        super("TagOpen", 7);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i == '!') {
            m4cVar.a(c7c.h0);
            return;
        }
        if (i == '/') {
            m4cVar.a(c7c.n);
            return;
        }
        if (i == '?') {
            m4cVar.a(c7c.g0);
            return;
        }
        if (ul1Var.o()) {
            m4cVar.d(true);
            m4cVar.c = c7c.r;
        } else {
            m4cVar.m(this);
            m4cVar.f('<');
            m4cVar.c = c7c.a;
        }
    }
}
