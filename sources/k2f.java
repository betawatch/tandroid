// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum k2f extends w3f {
    public k2f() {
        super("BeforeAttributeValue", 36);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char d = yk1Var.d();
        o2f o2fVar = w3f.g0;
        if (d == 0) {
            g1fVar.m(this);
            g1fVar.i.v((char) 65533);
            g1fVar.c = o2fVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                g1fVar.c = w3f.e0;
                return;
            }
            if (d != '`') {
                r1f r1fVar = w3f.a;
                if (d == 65535) {
                    g1fVar.l(this);
                    g1fVar.k();
                    g1fVar.c = r1fVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    yk1Var.q();
                    g1fVar.c = o2fVar;
                    return;
                }
                if (d == '\'') {
                    g1fVar.c = w3f.f0;
                    return;
                }
                switch (d) {
                    case jq7.w0 /* 60 */:
                    case jq7.x0 /* 61 */:
                        break;
                    case jq7.y0 /* 62 */:
                        g1fVar.m(this);
                        g1fVar.k();
                        g1fVar.c = r1fVar;
                        break;
                    default:
                        yk1Var.q();
                        g1fVar.c = o2fVar;
                        break;
                }
                return;
            }
            g1fVar.m(this);
            g1fVar.i.v(d);
            g1fVar.c = o2fVar;
        }
    }
}
