// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum p5c extends c7c {
    public p5c() {
        super("AfterAttributeName", 35);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        o5c o5cVar = c7c.Y;
        if (d == 0) {
            m4cVar.m(this);
            m4cVar.i.u((char) 65533);
            m4cVar.c = o5cVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    m4cVar.c = c7c.f0;
                    return;
                }
                x4c x4cVar = c7c.a;
                if (d == 65535) {
                    m4cVar.l(this);
                    m4cVar.c = x4cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case sv7.w0 /* 60 */:
                        break;
                    case sv7.x0 /* 61 */:
                        m4cVar.c = c7c.a0;
                        break;
                    case sv7.y0 /* 62 */:
                        m4cVar.k();
                        m4cVar.c = x4cVar;
                        break;
                    default:
                        m4cVar.i.A();
                        ul1Var.q();
                        m4cVar.c = o5cVar;
                        break;
                }
                return;
            }
            m4cVar.m(this);
            m4cVar.i.A();
            m4cVar.i.u(d);
            m4cVar.c = o5cVar;
        }
    }
}
