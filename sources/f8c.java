// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum f8c extends t9c {
    public f8c() {
        super("AttributeName", 34);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        String h = rl1Var.h(t9c.H0);
        y6c y6cVar = d7cVar.i;
        String str = y6cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        y6cVar.g = h;
        char d = rl1Var.d();
        if (d == 0) {
            d7cVar.m(this);
            d7cVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    d7cVar.c = t9c.f0;
                    return;
                }
                o7c o7cVar = t9c.a;
                if (d == 65535) {
                    d7cVar.l(this);
                    d7cVar.c = o7cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case xw7.w0 /* 60 */:
                            break;
                        case xw7.x0 /* 61 */:
                            d7cVar.c = t9c.a0;
                            break;
                        case xw7.y0 /* 62 */:
                            d7cVar.k();
                            d7cVar.c = o7cVar;
                            break;
                        default:
                            d7cVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            d7cVar.m(this);
            d7cVar.i.u(d);
            return;
        }
        d7cVar.c = t9c.Z;
    }
}
