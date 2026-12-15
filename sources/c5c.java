// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum c5c extends c7c {
    public c5c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            m4cVar.l(this);
            m4cVar.c = c7c.a;
            return;
        }
        char d = ul1Var.d();
        a5c a5cVar = c7c.L;
        if (d == 0) {
            m4cVar.m(this);
            m4cVar.f((char) 65533);
            m4cVar.c = a5cVar;
        } else {
            if (d == '-') {
                m4cVar.f(d);
                return;
            }
            if (d == '<') {
                m4cVar.c = c7c.O;
            } else if (d != '>') {
                m4cVar.f(d);
                m4cVar.c = a5cVar;
            } else {
                m4cVar.f(d);
                m4cVar.c = c7c.f;
            }
        }
    }
}
