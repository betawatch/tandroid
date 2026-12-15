// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum g6c extends c7c {
    public g6c() {
        super("Doctype", 50);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        h6c h6cVar = c7c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            m4cVar.c = h6cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                m4cVar.m(this);
                m4cVar.c = h6cVar;
                return;
            }
            m4cVar.l(this);
        }
        m4cVar.m(this);
        m4cVar.m.s();
        m4cVar.j();
        m4cVar.c = c7c.a;
    }
}
