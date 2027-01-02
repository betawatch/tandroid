// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum v3f extends w3f {
    public v3f() {
        super("EndTagOpen", 8);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        boolean j = yk1Var.j();
        r1f r1fVar = w3f.a;
        if (j) {
            g1fVar.l(this);
            g1fVar.h("</");
            g1fVar.c = r1fVar;
        } else if (yk1Var.o()) {
            g1fVar.d(false);
            g1fVar.c = w3f.r;
        } else if (yk1Var.m('>')) {
            g1fVar.m(this);
            g1fVar.a(r1fVar);
        } else {
            g1fVar.m(this);
            g1fVar.a(w3f.j0);
        }
    }
}
