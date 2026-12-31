// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum g1f extends s3f {
    public g1f() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(c1f c1fVar, fl1 fl1Var) {
        c1fVar.h("</".concat(c1fVar.h.toString()));
        fl1Var.q();
        c1fVar.c = s3f.c;
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.o()) {
            String e = fl1Var.e();
            c1fVar.i.y(e);
            c1fVar.h.append(e);
            return;
        }
        char d = fl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (c1fVar.n()) {
                c1fVar.c = s3f.a0;
                return;
            } else {
                e(c1fVar, fl1Var);
                return;
            }
        }
        if (d == '/') {
            if (c1fVar.n()) {
                c1fVar.c = s3f.i0;
                return;
            } else {
                e(c1fVar, fl1Var);
                return;
            }
        }
        if (d != '>') {
            e(c1fVar, fl1Var);
        } else if (!c1fVar.n()) {
            e(c1fVar, fl1Var);
        } else {
            c1fVar.k();
            c1fVar.c = s3f.a;
        }
    }
}
