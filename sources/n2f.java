// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum n2f extends w3f {
    public n2f() {
        super("Rcdata", 2);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        char i = yk1Var.i();
        if (i == 0) {
            g1fVar.m(this);
            yk1Var.a();
            g1fVar.f((char) 65533);
        } else {
            if (i == '&') {
                g1fVar.a(w3f.d);
                return;
            }
            if (i == '<') {
                g1fVar.a(w3f.s);
            } else if (i != 65535) {
                g1fVar.h(yk1Var.g('&', '<', 0));
            } else {
                g1fVar.g(new y0f());
            }
        }
    }
}
