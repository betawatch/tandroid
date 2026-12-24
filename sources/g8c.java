// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum g8c extends t9c {
    public g8c() {
        super("AfterAttributeName", 35);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        f8c f8cVar = t9c.Y;
        if (d == 0) {
            d7cVar.m(this);
            d7cVar.i.u((char) 65533);
            d7cVar.c = f8cVar;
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
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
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
                        d7cVar.i.A();
                        rl1Var.q();
                        d7cVar.c = f8cVar;
                        break;
                }
                return;
            }
            d7cVar.m(this);
            d7cVar.i.A();
            d7cVar.i.u(d);
            d7cVar.c = f8cVar;
        }
    }
}
