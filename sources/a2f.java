// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum a2f extends s3f {
    public a2f() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        x1f x1fVar = s3f.V;
        if (d == 0) {
            c1fVar.m(this);
            c1fVar.f((char) 65533);
            c1fVar.c = x1fVar;
            return;
        }
        if (d == '-') {
            c1fVar.f(d);
            return;
        }
        if (d == '<') {
            c1fVar.f(d);
            c1fVar.c = s3f.Y;
        } else if (d == '>') {
            c1fVar.f(d);
            c1fVar.c = s3f.f;
        } else if (d != 65535) {
            c1fVar.f(d);
            c1fVar.c = x1fVar;
        } else {
            c1fVar.l(this);
            c1fVar.c = s3f.a;
        }
    }
}
