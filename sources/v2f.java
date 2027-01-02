// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum v2f extends w3f {
    public v2f() {
        super("Comment", 46);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        w0f w0fVar = g1fVar.n;
        char i = yk1Var.i();
        if (i == 0) {
            g1fVar.m(this);
            yk1Var.a();
            w0fVar.e.append((char) 65533);
        } else if (i == '-') {
            g1fVar.a(w3f.o0);
        } else {
            if (i != 65535) {
                w0fVar.e.append(yk1Var.g('-', 0));
                return;
            }
            g1fVar.l(this);
            g1fVar.i();
            g1fVar.c = w3f.a;
        }
    }
}
