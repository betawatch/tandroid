// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum k0c extends v1c {
    public k0c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        String g = wk1Var.g(v1c.G0);
        int length = g.length();
        azb azbVar = fzbVar.i;
        if (length > 0) {
            azbVar.w(g);
        } else {
            azbVar.j = true;
        }
        char d = wk1Var.d();
        if (d == 0) {
            fzbVar.m(this);
            fzbVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            fzbVar.c = v1c.e0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                fzbVar.i.v(d);
                return;
            } else {
                fzbVar.l(this);
                fzbVar.c = v1c.a;
                return;
            }
        }
        int[] c = fzbVar.c('\"', true);
        azb azbVar2 = fzbVar.i;
        if (c != null) {
            azbVar2.x(c);
        } else {
            azbVar2.v('&');
        }
    }
}
