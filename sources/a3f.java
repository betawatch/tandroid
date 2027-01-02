// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum a3f extends w3f {
    public a3f() {
        super("Doctype", 50);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char d = yk1Var.d();
        b3f b3fVar = w3f.s0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            g1fVar.c = b3fVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                g1fVar.m(this);
                g1fVar.c = b3fVar;
                return;
            }
            g1fVar.l(this);
        }
        g1fVar.m(this);
        g1fVar.m.s();
        g1fVar.j();
        g1fVar.c = w3f.a;
    }
}
