// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum s4c extends e7c {
    public s4c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(o4c o4cVar, ul1 ul1Var) {
        o4cVar.h("</".concat(o4cVar.h.toString()));
        ul1Var.q();
        o4cVar.c = e7c.c;
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            String e = ul1Var.e();
            o4cVar.i.y(e);
            o4cVar.h.append(e);
            return;
        }
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (o4cVar.n()) {
                o4cVar.c = e7c.X;
                return;
            } else {
                e(o4cVar, ul1Var);
                return;
            }
        }
        if (d == '/') {
            if (o4cVar.n()) {
                o4cVar.c = e7c.f0;
                return;
            } else {
                e(o4cVar, ul1Var);
                return;
            }
        }
        if (d != '>') {
            e(o4cVar, ul1Var);
        } else if (!o4cVar.n()) {
            e(o4cVar, ul1Var);
        } else {
            o4cVar.k();
            o4cVar.c = e7c.a;
        }
    }
}
