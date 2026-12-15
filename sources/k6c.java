// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum k6c extends c7c {
    public k6c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            m4cVar.c = c7c.t0;
            return;
        }
        if (d == '\"') {
            m4cVar.m(this);
            m4cVar.c = c7c.u0;
            return;
        }
        if (d == '\'') {
            m4cVar.m(this);
            m4cVar.c = c7c.v0;
            return;
        }
        x4c x4cVar = c7c.a;
        if (d == '>') {
            m4cVar.m(this);
            m4cVar.j();
            m4cVar.c = x4cVar;
        } else if (d != 65535) {
            m4cVar.m(this);
            m4cVar.c = c7c.D0;
        } else {
            m4cVar.l(this);
            m4cVar.j();
            m4cVar.c = x4cVar;
        }
    }
}
