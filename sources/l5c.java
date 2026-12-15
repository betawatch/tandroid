// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum l5c extends t6c {
    public l5c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        String h = ul1Var.h(t6c.I0);
        if (h.length() > 0) {
            d4cVar.i.w(h);
        }
        char d = ul1Var.d();
        if (d == 0) {
            d4cVar.m(this);
            d4cVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                o4c o4cVar = t6c.a;
                if (d == 65535) {
                    d4cVar.l(this);
                    d4cVar.c = o4cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = d4cVar.c('>', true);
                        x3c x3cVar = d4cVar.i;
                        if (c != null) {
                            x3cVar.x(c);
                            return;
                        } else {
                            x3cVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case ov7.w0 /* 60 */:
                            case ov7.x0 /* 61 */:
                                break;
                            case ov7.y0 /* 62 */:
                                d4cVar.k();
                                d4cVar.c = o4cVar;
                                break;
                            default:
                                d4cVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            d4cVar.m(this);
            d4cVar.i.v(d);
            return;
        }
        d4cVar.c = t6c.X;
    }
}
