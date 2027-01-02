// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum l2f extends w3f {
    public l2f() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        String g = yk1Var.g(w3f.J0);
        int length = g.length();
        b1f b1fVar = g1fVar.i;
        if (length > 0) {
            b1fVar.w(g);
        } else {
            b1fVar.j = true;
        }
        char d = yk1Var.d();
        if (d == 0) {
            g1fVar.m(this);
            g1fVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            g1fVar.c = w3f.h0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                g1fVar.i.v(d);
                return;
            } else {
                g1fVar.l(this);
                g1fVar.c = w3f.a;
                return;
            }
        }
        int[] c = g1fVar.c('\"', true);
        b1f b1fVar2 = g1fVar.i;
        if (c != null) {
            b1fVar2.x(c);
        } else {
            b1fVar2.v('&');
        }
    }
}
