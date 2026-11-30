// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum ezb extends p0c {
    public ezb() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        String g = kk1Var.g(p0c.G0);
        int length = g.length();
        uxb uxbVar = zxbVar.i;
        if (length > 0) {
            uxbVar.w(g);
        } else {
            uxbVar.j = true;
        }
        char d = kk1Var.d();
        if (d == 0) {
            zxbVar.m(this);
            zxbVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            zxbVar.c = p0c.e0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                zxbVar.i.v(d);
                return;
            } else {
                zxbVar.l(this);
                zxbVar.c = p0c.a;
                return;
            }
        }
        int[] c = zxbVar.c('\"', true);
        uxb uxbVar2 = zxbVar.i;
        if (c != null) {
            uxbVar2.x(c);
        } else {
            uxbVar2.v('&');
        }
    }
}
