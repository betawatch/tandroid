// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum kqe extends vre {
    public kqe() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        String g = xl1Var.g(vre.J0);
        int length = g.length();
        ape apeVar = fpeVar.i;
        if (length > 0) {
            apeVar.w(g);
        } else {
            apeVar.j = true;
        }
        char d = xl1Var.d();
        if (d == 0) {
            fpeVar.m(this);
            fpeVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            fpeVar.c = vre.h0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                fpeVar.i.v(d);
                return;
            } else {
                fpeVar.l(this);
                fpeVar.c = vre.a;
                return;
            }
        }
        int[] c = fpeVar.c('\"', true);
        ape apeVar2 = fpeVar.i;
        if (c != null) {
            apeVar2.x(c);
        } else {
            apeVar2.v('&');
        }
    }
}
