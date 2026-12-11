// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum q3c extends a5c {
    public q3c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        String g = rl1Var.g(a5c.F0);
        int length = g.length();
        f2c f2cVar = k2cVar.i;
        if (length > 0) {
            f2cVar.w(g);
        } else {
            f2cVar.j = true;
        }
        char d = rl1Var.d();
        if (d == 0) {
            k2cVar.m(this);
            k2cVar.i.v((char) 65533);
            return;
        }
        if (d == 65535) {
            k2cVar.l(this);
            k2cVar.c = a5c.a;
            return;
        }
        if (d != '&') {
            if (d != '\'') {
                k2cVar.i.v(d);
                return;
            } else {
                k2cVar.c = a5c.e0;
                return;
            }
        }
        int[] c = k2cVar.c('\'', true);
        f2c f2cVar2 = k2cVar.i;
        if (c != null) {
            f2cVar2.x(c);
        } else {
            f2cVar2.v('&');
        }
    }
}
