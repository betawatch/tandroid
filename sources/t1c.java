// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum t1c extends f4c {
    public t1c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(p1c p1cVar, jl1 jl1Var) {
        p1cVar.h("</".concat(p1cVar.h.toString()));
        jl1Var.q();
        p1cVar.c = f4c.c;
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            String e = jl1Var.e();
            p1cVar.i.y(e);
            p1cVar.h.append(e);
            return;
        }
        char d = jl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (p1cVar.n()) {
                p1cVar.c = f4c.X;
                return;
            } else {
                e(p1cVar, jl1Var);
                return;
            }
        }
        if (d == '/') {
            if (p1cVar.n()) {
                p1cVar.c = f4c.f0;
                return;
            } else {
                e(p1cVar, jl1Var);
                return;
            }
        }
        if (d != '>') {
            e(p1cVar, jl1Var);
        } else if (!p1cVar.n()) {
            e(p1cVar, jl1Var);
        } else {
            p1cVar.k();
            p1cVar.c = f4c.a;
        }
    }
}
