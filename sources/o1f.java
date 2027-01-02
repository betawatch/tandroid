// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum o1f extends w3f {
    public o1f() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char d = yk1Var.d();
        if (d == '!') {
            g1fVar.h("<!");
            g1fVar.c = w3f.M;
        } else if (d == '/') {
            g1fVar.e();
            g1fVar.c = w3f.K;
        } else {
            g1fVar.h("<");
            yk1Var.q();
            g1fVar.c = w3f.f;
        }
    }
}
