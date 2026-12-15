// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum o4c extends a7c {
    public o4c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(k4c k4cVar, ul1 ul1Var) {
        k4cVar.h("</".concat(k4cVar.h.toString()));
        ul1Var.q();
        k4cVar.c = a7c.c;
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            String e = ul1Var.e();
            k4cVar.i.y(e);
            k4cVar.h.append(e);
            return;
        }
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (k4cVar.n()) {
                k4cVar.c = a7c.X;
                return;
            } else {
                e(k4cVar, ul1Var);
                return;
            }
        }
        if (d == '/') {
            if (k4cVar.n()) {
                k4cVar.c = a7c.f0;
                return;
            } else {
                e(k4cVar, ul1Var);
                return;
            }
        }
        if (d != '>') {
            e(k4cVar, ul1Var);
        } else if (!k4cVar.n()) {
            e(k4cVar, ul1Var);
        } else {
            k4cVar.k();
            k4cVar.c = a7c.a;
        }
    }
}
