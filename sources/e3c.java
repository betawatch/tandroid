// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum e3c extends m4c {
    public e3c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        String h = pl1Var.h(m4c.I0);
        if (h.length() > 0) {
            w1cVar.i.w(h);
        }
        char d = pl1Var.d();
        if (d == 0) {
            w1cVar.m(this);
            w1cVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                h2c h2cVar = m4c.a;
                if (d == 65535) {
                    w1cVar.l(this);
                    w1cVar.c = h2cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = w1cVar.c('>', true);
                        r1c r1cVar = w1cVar.i;
                        if (c != null) {
                            r1cVar.x(c);
                            return;
                        } else {
                            r1cVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case yt7.w0 /* 60 */:
                            case yt7.x0 /* 61 */:
                                break;
                            case yt7.y0 /* 62 */:
                                w1cVar.k();
                                w1cVar.c = h2cVar;
                                break;
                            default:
                                w1cVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            w1cVar.m(this);
            w1cVar.i.v(d);
            return;
        }
        w1cVar.c = m4c.X;
    }
}
