// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum h2f extends s3f {
    public h2f() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        String g = fl1Var.g(s3f.J0);
        int length = g.length();
        x0f x0fVar = c1fVar.i;
        if (length > 0) {
            x0fVar.w(g);
        } else {
            x0fVar.j = true;
        }
        char d = fl1Var.d();
        if (d == 0) {
            c1fVar.m(this);
            c1fVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            c1fVar.c = s3f.h0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                c1fVar.i.v(d);
                return;
            } else {
                c1fVar.l(this);
                c1fVar.c = s3f.a;
                return;
            }
        }
        int[] c = c1fVar.c('\"', true);
        x0f x0fVar2 = c1fVar.i;
        if (c != null) {
            x0fVar2.x(c);
        } else {
            x0fVar2.v('&');
        }
    }
}
