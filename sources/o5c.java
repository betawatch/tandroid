// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum o5c extends c7c {
    public o5c() {
        super("AttributeName", 34);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        String h = ul1Var.h(c7c.H0);
        g4c g4cVar = m4cVar.i;
        String str = g4cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        g4cVar.g = h;
        char d = ul1Var.d();
        if (d == 0) {
            m4cVar.m(this);
            m4cVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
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
                            m4cVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            m4cVar.m(this);
            m4cVar.i.u(d);
            return;
        }
        m4cVar.c = c7c.Z;
    }
}
