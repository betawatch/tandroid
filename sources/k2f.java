// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum k2f extends s3f {
    public k2f() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        String h = fl1Var.h(s3f.L0);
        if (h.length() > 0) {
            c1fVar.i.w(h);
        }
        char d = fl1Var.d();
        if (d == 0) {
            c1fVar.m(this);
            c1fVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                n1f n1fVar = s3f.a;
                if (d == 65535) {
                    c1fVar.l(this);
                    c1fVar.c = n1fVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = c1fVar.c('>', true);
                        x0f x0fVar = c1fVar.i;
                        if (c != null) {
                            x0fVar.x(c);
                            return;
                        } else {
                            x0fVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case ws7.w0 /* 60 */:
                            case ws7.x0 /* 61 */:
                                break;
                            case ws7.y0 /* 62 */:
                                c1fVar.k();
                                c1fVar.c = n1fVar;
                                break;
                            default:
                                c1fVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            c1fVar.m(this);
            c1fVar.i.v(d);
            return;
        }
        c1fVar.c = s3f.a0;
    }
}
