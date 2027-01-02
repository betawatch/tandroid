// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum u1f extends w3f {
    public u1f() {
        super("ScriptDataEscaped", 21);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        if (yk1Var.j()) {
            g1fVar.l(this);
            g1fVar.c = w3f.a;
            return;
        }
        char i = yk1Var.i();
        if (i == 0) {
            g1fVar.m(this);
            yk1Var.a();
            g1fVar.f((char) 65533);
        } else if (i == '-') {
            g1fVar.f('-');
            g1fVar.a(w3f.P);
        } else if (i != '<') {
            g1fVar.h(yk1Var.g('-', '<', 0));
        } else {
            g1fVar.a(w3f.R);
        }
    }
}
