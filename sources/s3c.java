// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum s3c extends a5c {
    public s3c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        String h = rl1Var.h(a5c.I0);
        if (h.length() > 0) {
            k2cVar.i.w(h);
        }
        char d = rl1Var.d();
        if (d == 0) {
            k2cVar.m(this);
            k2cVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                v2c v2cVar = a5c.a;
                if (d == 65535) {
                    k2cVar.l(this);
                    k2cVar.c = v2cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = k2cVar.c('>', true);
                        f2c f2cVar = k2cVar.i;
                        if (c != null) {
                            f2cVar.x(c);
                            return;
                        } else {
                            f2cVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case ru7.w0 /* 60 */:
                            case ru7.x0 /* 61 */:
                                break;
                            case ru7.y0 /* 62 */:
                                k2cVar.k();
                                k2cVar.c = v2cVar;
                                break;
                            default:
                                k2cVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            k2cVar.m(this);
            k2cVar.i.v(d);
            return;
        }
        k2cVar.c = a5c.X;
    }
}
