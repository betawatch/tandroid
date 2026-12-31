// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum m3f extends s3f {
    public m3f() {
        super("BogusDoctype", 65);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        n1f n1fVar = s3f.a;
        if (d == '>') {
            c1fVar.j();
            c1fVar.c = n1fVar;
        } else {
            if (d != 65535) {
                return;
            }
            c1fVar.j();
            c1fVar.c = n1fVar;
        }
    }
}
