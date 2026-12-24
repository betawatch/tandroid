// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum h8c extends t9c {
    public h8c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        l8c l8cVar = t9c.d0;
        if (d == 0) {
            d7cVar.m(this);
            d7cVar.i.v((char) 65533);
            d7cVar.c = l8cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                d7cVar.c = t9c.b0;
                return;
            }
            if (d != '`') {
                o7c o7cVar = t9c.a;
                if (d == 65535) {
                    d7cVar.l(this);
                    d7cVar.k();
                    d7cVar.c = o7cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    rl1Var.q();
                    d7cVar.c = l8cVar;
                    return;
                }
                if (d == '\'') {
                    d7cVar.c = t9c.c0;
                    return;
                }
                switch (d) {
                    case xw7.w0 /* 60 */:
                    case xw7.x0 /* 61 */:
                        break;
                    case xw7.y0 /* 62 */:
                        d7cVar.m(this);
                        d7cVar.k();
                        d7cVar.c = o7cVar;
                        break;
                    default:
                        rl1Var.q();
                        d7cVar.c = l8cVar;
                        break;
                }
                return;
            }
            d7cVar.m(this);
            d7cVar.i.v(d);
            d7cVar.c = l8cVar;
        }
    }
}
