// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum m2f extends s3f {
    public m2f() {
        super("SelfClosingStartTag", 41);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        n1f n1fVar = s3f.a;
        if (d == '>') {
            c1fVar.i.l = true;
            c1fVar.k();
            c1fVar.c = n1fVar;
        } else if (d == 65535) {
            c1fVar.l(this);
            c1fVar.c = n1fVar;
        } else {
            c1fVar.m(this);
            fl1Var.q();
            c1fVar.c = s3f.a0;
        }
    }
}
