// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum e2f extends w3f {
    public e2f() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char d = yk1Var.d();
        b2f b2fVar = w3f.V;
        if (d == 0) {
            g1fVar.m(this);
            g1fVar.f((char) 65533);
            g1fVar.c = b2fVar;
            return;
        }
        if (d == '-') {
            g1fVar.f(d);
            return;
        }
        if (d == '<') {
            g1fVar.f(d);
            g1fVar.c = w3f.Y;
        } else if (d == '>') {
            g1fVar.f(d);
            g1fVar.c = w3f.f;
        } else if (d != 65535) {
            g1fVar.f(d);
            g1fVar.c = b2fVar;
        } else {
            g1fVar.l(this);
            g1fVar.c = w3f.a;
        }
    }
}
