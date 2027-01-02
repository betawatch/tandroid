// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum k1f extends w3f {
    public k1f() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(g1f g1fVar, yk1 yk1Var) {
        g1fVar.h("</".concat(g1fVar.h.toString()));
        yk1Var.q();
        g1fVar.c = w3f.c;
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        if (yk1Var.o()) {
            String e = yk1Var.e();
            g1fVar.i.y(e);
            g1fVar.h.append(e);
            return;
        }
        char d = yk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (g1fVar.n()) {
                g1fVar.c = w3f.a0;
                return;
            } else {
                e(g1fVar, yk1Var);
                return;
            }
        }
        if (d == '/') {
            if (g1fVar.n()) {
                g1fVar.c = w3f.i0;
                return;
            } else {
                e(g1fVar, yk1Var);
                return;
            }
        }
        if (d != '>') {
            e(g1fVar, yk1Var);
        } else if (!g1fVar.n()) {
            e(g1fVar, yk1Var);
        } else {
            g1fVar.k();
            g1fVar.c = w3f.a;
        }
    }
}
