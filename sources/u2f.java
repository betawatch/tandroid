// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum u2f extends w3f {
    public u2f() {
        super("CommentStartDash", 45);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        w0f w0fVar = g1fVar.n;
        char d = yk1Var.d();
        v2f v2fVar = w3f.n0;
        if (d == 0) {
            g1fVar.m(this);
            w0fVar.e.append((char) 65533);
            g1fVar.c = v2fVar;
            return;
        }
        if (d == '-') {
            g1fVar.c = w3f.m0;
            return;
        }
        r1f r1fVar = w3f.a;
        if (d == '>') {
            g1fVar.m(this);
            g1fVar.i();
            g1fVar.c = r1fVar;
        } else if (d != 65535) {
            w0fVar.e.append(d);
            g1fVar.c = v2fVar;
        } else {
            g1fVar.l(this);
            g1fVar.i();
            g1fVar.c = r1fVar;
        }
    }
}
