// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum c3c extends m4c {
    public c3c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        String g = pl1Var.g(m4c.F0);
        int length = g.length();
        r1c r1cVar = w1cVar.i;
        if (length > 0) {
            r1cVar.w(g);
        } else {
            r1cVar.j = true;
        }
        char d = pl1Var.d();
        if (d == 0) {
            w1cVar.m(this);
            w1cVar.i.v((char) 65533);
            return;
        }
        if (d == 65535) {
            w1cVar.l(this);
            w1cVar.c = m4c.a;
            return;
        }
        if (d != '&') {
            if (d != '\'') {
                w1cVar.i.v(d);
                return;
            } else {
                w1cVar.c = m4c.e0;
                return;
            }
        }
        int[] c = w1cVar.c('\'', true);
        r1c r1cVar2 = w1cVar.i;
        if (c != null) {
            r1cVar2.x(c);
        } else {
            r1cVar2.v('&');
        }
    }
}
