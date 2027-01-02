// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum j2f extends w3f {
    public j2f() {
        super("AfterAttributeName", 35);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char d = yk1Var.d();
        i2f i2fVar = w3f.b0;
        if (d == 0) {
            g1fVar.m(this);
            g1fVar.i.u((char) 65533);
            g1fVar.c = i2fVar;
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
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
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
                        g1fVar.i.A();
                        yk1Var.q();
                        g1fVar.c = i2fVar;
                        break;
                }
                return;
            }
            g1fVar.m(this);
            g1fVar.i.A();
            g1fVar.i.u(d);
            g1fVar.c = i2fVar;
        }
    }
}
