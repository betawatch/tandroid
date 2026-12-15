// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum q5c extends c7c {
    public q5c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        u5c u5cVar = c7c.d0;
        if (d == 0) {
            m4cVar.m(this);
            m4cVar.i.v((char) 65533);
            m4cVar.c = u5cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                m4cVar.c = c7c.b0;
                return;
            }
            if (d != '`') {
                x4c x4cVar = c7c.a;
                if (d == 65535) {
                    m4cVar.l(this);
                    m4cVar.k();
                    m4cVar.c = x4cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    ul1Var.q();
                    m4cVar.c = u5cVar;
                    return;
                }
                if (d == '\'') {
                    m4cVar.c = c7c.c0;
                    return;
                }
                switch (d) {
                    case sv7.w0 /* 60 */:
                    case sv7.x0 /* 61 */:
                        break;
                    case sv7.y0 /* 62 */:
                        m4cVar.m(this);
                        m4cVar.k();
                        m4cVar.c = x4cVar;
                        break;
                    default:
                        ul1Var.q();
                        m4cVar.c = u5cVar;
                        break;
                }
                return;
            }
            m4cVar.m(this);
            m4cVar.i.v(d);
            m4cVar.c = u5cVar;
        }
    }
}
