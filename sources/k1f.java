// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum k1f extends s3f {
    public k1f() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        if (d == '!') {
            c1fVar.h("<!");
            c1fVar.c = s3f.M;
        } else if (d == '/') {
            c1fVar.e();
            c1fVar.c = s3f.K;
        } else {
            c1fVar.h("<");
            fl1Var.q();
            c1fVar.c = s3f.f;
        }
    }
}
