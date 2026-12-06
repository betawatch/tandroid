// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum a2c extends m4c {
    public a2c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(w1c w1cVar, pl1 pl1Var) {
        w1cVar.h("</".concat(w1cVar.h.toString()));
        pl1Var.q();
        w1cVar.c = m4c.c;
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.o()) {
            String e = pl1Var.e();
            w1cVar.i.y(e);
            w1cVar.h.append(e);
            return;
        }
        char d = pl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (w1cVar.n()) {
                w1cVar.c = m4c.X;
                return;
            } else {
                e(w1cVar, pl1Var);
                return;
            }
        }
        if (d == '/') {
            if (w1cVar.n()) {
                w1cVar.c = m4c.f0;
                return;
            } else {
                e(w1cVar, pl1Var);
                return;
            }
        }
        if (d != '>') {
            e(w1cVar, pl1Var);
        } else if (!w1cVar.n()) {
            e(w1cVar, pl1Var);
        } else {
            w1cVar.k();
            w1cVar.c = m4c.a;
        }
    }
}
