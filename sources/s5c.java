// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum s5c extends a7c {
    public s5c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        String h = ul1Var.h(a7c.I0);
        if (h.length() > 0) {
            k4cVar.i.w(h);
        }
        char d = ul1Var.d();
        if (d == 0) {
            k4cVar.m(this);
            k4cVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                v4c v4cVar = a7c.a;
                if (d == 65535) {
                    k4cVar.l(this);
                    k4cVar.c = v4cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = k4cVar.c('>', true);
                        e4c e4cVar = k4cVar.i;
                        if (c != null) {
                            e4cVar.x(c);
                            return;
                        } else {
                            e4cVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case rv7.w0 /* 60 */:
                            case rv7.x0 /* 61 */:
                                break;
                            case rv7.y0 /* 62 */:
                                k4cVar.k();
                                k4cVar.c = v4cVar;
                                break;
                            default:
                                k4cVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            k4cVar.m(this);
            k4cVar.i.v(d);
            return;
        }
        k4cVar.c = a7c.X;
    }
}
