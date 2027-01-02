// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum o2f extends w3f {
    public o2f() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        String h = yk1Var.h(w3f.L0);
        if (h.length() > 0) {
            g1fVar.i.w(h);
        }
        char d = yk1Var.d();
        if (d == 0) {
            g1fVar.m(this);
            g1fVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                r1f r1fVar = w3f.a;
                if (d == 65535) {
                    g1fVar.l(this);
                    g1fVar.c = r1fVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = g1fVar.c('>', true);
                        b1f b1fVar = g1fVar.i;
                        if (c != null) {
                            b1fVar.x(c);
                            return;
                        } else {
                            b1fVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case jq7.w0 /* 60 */:
                            case jq7.x0 /* 61 */:
                                break;
                            case jq7.y0 /* 62 */:
                                g1fVar.k();
                                g1fVar.c = r1fVar;
                                break;
                            default:
                                g1fVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            g1fVar.m(this);
            g1fVar.i.v(d);
            return;
        }
        g1fVar.c = w3f.a0;
    }
}
