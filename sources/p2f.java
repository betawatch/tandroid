// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum p2f extends w3f {
    public p2f() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char d = yk1Var.d();
        h2f h2fVar = w3f.a0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            g1fVar.c = h2fVar;
            return;
        }
        if (d == '/') {
            g1fVar.c = w3f.i0;
            return;
        }
        r1f r1fVar = w3f.a;
        if (d == '>') {
            g1fVar.k();
            g1fVar.c = r1fVar;
        } else if (d == 65535) {
            g1fVar.l(this);
            g1fVar.c = r1fVar;
        } else {
            g1fVar.m(this);
            yk1Var.q();
            g1fVar.c = h2fVar;
        }
    }
}
