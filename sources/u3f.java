// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum u3f extends w3f {
    public u3f() {
        super("TagOpen", 7);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char i = yk1Var.i();
        if (i == '!') {
            g1fVar.a(w3f.k0);
            return;
        }
        if (i == '/') {
            g1fVar.a(w3f.n);
            return;
        }
        if (i == '?') {
            g1fVar.a(w3f.j0);
            return;
        }
        if (yk1Var.o()) {
            g1fVar.d(true);
            g1fVar.c = w3f.r;
        } else {
            g1fVar.m(this);
            g1fVar.f('<');
            g1fVar.c = w3f.a;
        }
    }
}
