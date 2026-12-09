// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum u2c extends g5c {
    public u2c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(q2c q2cVar, ul1 ul1Var) {
        q2cVar.h("</".concat(q2cVar.h.toString()));
        ul1Var.q();
        q2cVar.c = g5c.c;
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            String e = ul1Var.e();
            q2cVar.i.y(e);
            q2cVar.h.append(e);
            return;
        }
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (q2cVar.n()) {
                q2cVar.c = g5c.X;
                return;
            } else {
                e(q2cVar, ul1Var);
                return;
            }
        }
        if (d == '/') {
            if (q2cVar.n()) {
                q2cVar.c = g5c.f0;
                return;
            } else {
                e(q2cVar, ul1Var);
                return;
            }
        }
        if (d != '>') {
            e(q2cVar, ul1Var);
        } else if (!q2cVar.n()) {
            e(q2cVar, ul1Var);
        } else {
            q2cVar.k();
            q2cVar.c = g5c.a;
        }
    }
}
