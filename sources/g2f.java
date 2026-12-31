// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum g2f extends s3f {
    public g2f() {
        super("BeforeAttributeValue", 36);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        k2f k2fVar = s3f.g0;
        if (d == 0) {
            c1fVar.m(this);
            c1fVar.i.v((char) 65533);
            c1fVar.c = k2fVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                c1fVar.c = s3f.e0;
                return;
            }
            if (d != '`') {
                n1f n1fVar = s3f.a;
                if (d == 65535) {
                    c1fVar.l(this);
                    c1fVar.k();
                    c1fVar.c = n1fVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    fl1Var.q();
                    c1fVar.c = k2fVar;
                    return;
                }
                if (d == '\'') {
                    c1fVar.c = s3f.f0;
                    return;
                }
                switch (d) {
                    case ws7.w0 /* 60 */:
                    case ws7.x0 /* 61 */:
                        break;
                    case ws7.y0 /* 62 */:
                        c1fVar.m(this);
                        c1fVar.k();
                        c1fVar.c = n1fVar;
                        break;
                    default:
                        fl1Var.q();
                        c1fVar.c = k2fVar;
                        break;
                }
                return;
            }
            c1fVar.m(this);
            c1fVar.i.v(d);
            c1fVar.c = k2fVar;
        }
    }
}
