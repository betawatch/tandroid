// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum v1f extends w3f {
    public v1f() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        if (yk1Var.j()) {
            g1fVar.l(this);
            g1fVar.c = w3f.a;
            return;
        }
        char d = yk1Var.d();
        u1f u1fVar = w3f.O;
        if (d == 0) {
            g1fVar.m(this);
            g1fVar.f((char) 65533);
            g1fVar.c = u1fVar;
        } else if (d == '-') {
            g1fVar.f(d);
            g1fVar.c = w3f.Q;
        } else if (d == '<') {
            g1fVar.c = w3f.R;
        } else {
            g1fVar.f(d);
            g1fVar.c = u1fVar;
        }
    }
}
