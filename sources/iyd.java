// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum iyd extends u0e {
    public iyd() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(eyd eydVar, in1 in1Var) {
        eydVar.h("</".concat(eydVar.h.toString()));
        in1Var.q();
        eydVar.c = u0e.c;
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.o()) {
            String e = in1Var.e();
            eydVar.i.y(e);
            eydVar.h.append(e);
            return;
        }
        char d = in1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (eydVar.n()) {
                eydVar.c = u0e.a0;
                return;
            } else {
                e(eydVar, in1Var);
                return;
            }
        }
        if (d == '/') {
            if (eydVar.n()) {
                eydVar.c = u0e.i0;
                return;
            } else {
                e(eydVar, in1Var);
                return;
            }
        }
        if (d != '>') {
            e(eydVar, in1Var);
        } else if (!eydVar.n()) {
            e(eydVar, in1Var);
        } else {
            eydVar.k();
            eydVar.c = u0e.a;
        }
    }
}
