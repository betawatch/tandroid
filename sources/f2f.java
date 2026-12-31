// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum f2f extends s3f {
    public f2f() {
        super("AfterAttributeName", 35);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        e2f e2fVar = s3f.b0;
        if (d == 0) {
            c1fVar.m(this);
            c1fVar.i.u((char) 65533);
            c1fVar.c = e2fVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    c1fVar.c = s3f.i0;
                    return;
                }
                n1f n1fVar = s3f.a;
                if (d == 65535) {
                    c1fVar.l(this);
                    c1fVar.c = n1fVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case ws7.w0 /* 60 */:
                        break;
                    case ws7.x0 /* 61 */:
                        c1fVar.c = s3f.d0;
                        break;
                    case ws7.y0 /* 62 */:
                        c1fVar.k();
                        c1fVar.c = n1fVar;
                        break;
                    default:
                        c1fVar.i.A();
                        fl1Var.q();
                        c1fVar.c = e2fVar;
                        break;
                }
                return;
            }
            c1fVar.m(this);
            c1fVar.i.A();
            c1fVar.i.u(d);
            c1fVar.c = e2fVar;
        }
    }
}
