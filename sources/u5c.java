// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum u5c extends c7c {
    public u5c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        String h = ul1Var.h(c7c.I0);
        if (h.length() > 0) {
            m4cVar.i.w(h);
        }
        char d = ul1Var.d();
        if (d == 0) {
            m4cVar.m(this);
            m4cVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                x4c x4cVar = c7c.a;
                if (d == 65535) {
                    m4cVar.l(this);
                    m4cVar.c = x4cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = m4cVar.c('>', true);
                        g4c g4cVar = m4cVar.i;
                        if (c != null) {
                            g4cVar.x(c);
                            return;
                        } else {
                            g4cVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case sv7.w0 /* 60 */:
                            case sv7.x0 /* 61 */:
                                break;
                            case sv7.y0 /* 62 */:
                                m4cVar.k();
                                m4cVar.c = x4cVar;
                                break;
                            default:
                                m4cVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            m4cVar.m(this);
            m4cVar.i.v(d);
            return;
        }
        m4cVar.c = c7c.X;
    }
}
