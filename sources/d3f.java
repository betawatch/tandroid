// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum d3f extends w3f {
    public d3f() {
        super("AfterDoctypeName", 53);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        boolean j = yk1Var.j();
        r1f r1fVar = w3f.a;
        if (j) {
            g1fVar.l(this);
            g1fVar.j();
            g1fVar.c = r1fVar;
            return;
        }
        if (yk1Var.n('\t', '\n', '\r', '\f', ' ')) {
            yk1Var.a();
            return;
        }
        if (yk1Var.m('>')) {
            g1fVar.j();
            g1fVar.a(r1fVar);
        } else if (yk1Var.l("PUBLIC")) {
            g1fVar.c = w3f.v0;
        } else if (yk1Var.l("SYSTEM")) {
            g1fVar.c = w3f.B0;
        } else {
            g1fVar.m(this);
            g1fVar.a(w3f.G0);
        }
    }
}
