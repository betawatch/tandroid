// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum l3f extends w3f {
    public l3f() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char d = yk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            g1fVar.c = w3f.C0;
            return;
        }
        if (d == '\"') {
            g1fVar.m(this);
            g1fVar.c = w3f.D0;
            return;
        }
        if (d == '\'') {
            g1fVar.m(this);
            g1fVar.c = w3f.E0;
            return;
        }
        r1f r1fVar = w3f.a;
        if (d == '>') {
            g1fVar.m(this);
            g1fVar.j();
            g1fVar.c = r1fVar;
        } else if (d != 65535) {
            g1fVar.m(this);
            g1fVar.j();
        } else {
            g1fVar.l(this);
            g1fVar.j();
            g1fVar.c = r1fVar;
        }
    }
}
