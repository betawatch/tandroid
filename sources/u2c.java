// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum u2c extends f4c {
    public u2c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        String g = jl1Var.g(f4c.G0);
        int length = g.length();
        k1c k1cVar = p1cVar.i;
        if (length > 0) {
            k1cVar.w(g);
        } else {
            k1cVar.j = true;
        }
        char d = jl1Var.d();
        if (d == 0) {
            p1cVar.m(this);
            p1cVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            p1cVar.c = f4c.e0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                p1cVar.i.v(d);
                return;
            } else {
                p1cVar.l(this);
                p1cVar.c = f4c.a;
                return;
            }
        }
        int[] c = p1cVar.c('\"', true);
        k1c k1cVar2 = p1cVar.i;
        if (c != null) {
            k1cVar2.x(c);
        } else {
            k1cVar2.v('&');
        }
    }
}
