// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum kzd extends u0e {
    public kzd() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        String g = in1Var.g(u0e.I0);
        int length = g.length();
        zxd zxdVar = eydVar.i;
        if (length > 0) {
            zxdVar.w(g);
        } else {
            zxdVar.j = true;
        }
        char d = in1Var.d();
        if (d == 0) {
            eydVar.m(this);
            eydVar.i.v((char) 65533);
            return;
        }
        if (d == 65535) {
            eydVar.l(this);
            eydVar.c = u0e.a;
            return;
        }
        if (d != '&') {
            if (d != '\'') {
                eydVar.i.v(d);
                return;
            } else {
                eydVar.c = u0e.h0;
                return;
            }
        }
        int[] c = eydVar.c('\'', true);
        zxd zxdVar2 = eydVar.i;
        if (c != null) {
            zxdVar2.x(c);
        } else {
            zxdVar2.v('&');
        }
    }
}
