// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum n0c extends x1c {
    public n0c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        String g = wk1Var.g(x1c.F0);
        int length = g.length();
        czb czbVar = hzbVar.i;
        if (length > 0) {
            czbVar.w(g);
        } else {
            czbVar.j = true;
        }
        char d = wk1Var.d();
        if (d == 0) {
            hzbVar.m(this);
            hzbVar.i.v((char) 65533);
            return;
        }
        if (d == 65535) {
            hzbVar.l(this);
            hzbVar.c = x1c.a;
            return;
        }
        if (d != '&') {
            if (d != '\'') {
                hzbVar.i.v(d);
                return;
            } else {
                hzbVar.c = x1c.e0;
                return;
            }
        }
        int[] c = hzbVar.c('\'', true);
        czb czbVar2 = hzbVar.i;
        if (c != null) {
            czbVar2.x(c);
        } else {
            czbVar2.v('&');
        }
    }
}
