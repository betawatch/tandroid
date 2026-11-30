// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum dyb extends p0c {
    public dyb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(zxb zxbVar, kk1 kk1Var) {
        zxbVar.h("</".concat(zxbVar.h.toString()));
        kk1Var.q();
        zxbVar.c = p0c.c;
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            String e = kk1Var.e();
            zxbVar.i.y(e);
            zxbVar.h.append(e);
            return;
        }
        char d = kk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (zxbVar.n()) {
                zxbVar.c = p0c.X;
                return;
            } else {
                e(zxbVar, kk1Var);
                return;
            }
        }
        if (d == '/') {
            if (zxbVar.n()) {
                zxbVar.c = p0c.f0;
                return;
            } else {
                e(zxbVar, kk1Var);
                return;
            }
        }
        if (d != '>') {
            e(zxbVar, kk1Var);
        } else if (!zxbVar.n()) {
            e(zxbVar, kk1Var);
        } else {
            zxbVar.k();
            zxbVar.c = p0c.a;
        }
    }
}
