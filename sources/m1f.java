// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum m1f extends w3f {
    public m1f() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        if (yk1Var.o()) {
            g1fVar.d(false);
            g1fVar.c = w3f.I;
        } else {
            g1fVar.h("</");
            g1fVar.c = w3f.e;
        }
    }
}
