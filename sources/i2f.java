// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum i2f extends w3f {
    public i2f() {
        super("AttributeName", 34);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        String h = yk1Var.h(w3f.K0);
        b1f b1fVar = g1fVar.i;
        String str = b1fVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        b1fVar.g = h;
        char d = yk1Var.d();
        if (d == 0) {
            g1fVar.m(this);
            g1fVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    g1fVar.c = w3f.i0;
                    return;
                }
                r1f r1fVar = w3f.a;
                if (d == 65535) {
                    g1fVar.l(this);
                    g1fVar.c = r1fVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case jq7.w0 /* 60 */:
                            break;
                        case jq7.x0 /* 61 */:
                            g1fVar.c = w3f.d0;
                            break;
                        case jq7.y0 /* 62 */:
                            g1fVar.k();
                            g1fVar.c = r1fVar;
                            break;
                        default:
                            g1fVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            g1fVar.m(this);
            g1fVar.i.u(d);
            return;
        }
        g1fVar.c = w3f.c0;
    }
}
