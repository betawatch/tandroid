// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum a3f extends s3f {
    public a3f() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            c1fVar.c = s3f.w0;
            return;
        }
        if (d == '\"') {
            c1fVar.m(this);
            c1fVar.c = s3f.x0;
            return;
        }
        if (d == '\'') {
            c1fVar.m(this);
            c1fVar.c = s3f.y0;
            return;
        }
        n1f n1fVar = s3f.a;
        if (d == '>') {
            c1fVar.m(this);
            c1fVar.j();
            c1fVar.c = n1fVar;
        } else if (d != 65535) {
            c1fVar.m(this);
            c1fVar.c = s3f.G0;
        } else {
            c1fVar.l(this);
            c1fVar.j();
            c1fVar.c = n1fVar;
        }
    }
}
