// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum g1c extends q2c {
    public g1c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        String g = jl1Var.g(q2c.F0);
        int length = g.length();
        vzb vzbVar = a0cVar.i;
        if (length > 0) {
            vzbVar.w(g);
        } else {
            vzbVar.j = true;
        }
        char d = jl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.i.v((char) 65533);
            return;
        }
        if (d == 65535) {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
            return;
        }
        if (d != '&') {
            if (d != '\'') {
                a0cVar.i.v(d);
                return;
            } else {
                a0cVar.c = q2c.e0;
                return;
            }
        }
        int[] c = a0cVar.c('\'', true);
        vzb vzbVar2 = a0cVar.i;
        if (c != null) {
            vzbVar2.x(c);
        } else {
            vzbVar2.v('&');
        }
    }
}
