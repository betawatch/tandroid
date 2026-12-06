// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum a3c extends m4c {
    public a3c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        e3c e3cVar = m4c.d0;
        if (d == 0) {
            w1cVar.m(this);
            w1cVar.i.v((char) 65533);
            w1cVar.c = e3cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                w1cVar.c = m4c.b0;
                return;
            }
            if (d != '`') {
                h2c h2cVar = m4c.a;
                if (d == 65535) {
                    w1cVar.l(this);
                    w1cVar.k();
                    w1cVar.c = h2cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    pl1Var.q();
                    w1cVar.c = e3cVar;
                    return;
                }
                if (d == '\'') {
                    w1cVar.c = m4c.c0;
                    return;
                }
                switch (d) {
                    case yt7.w0 /* 60 */:
                    case yt7.x0 /* 61 */:
                        break;
                    case yt7.y0 /* 62 */:
                        w1cVar.m(this);
                        w1cVar.k();
                        w1cVar.c = h2cVar;
                        break;
                    default:
                        pl1Var.q();
                        w1cVar.c = e3cVar;
                        break;
                }
                return;
            }
            w1cVar.m(this);
            w1cVar.i.v(d);
            w1cVar.c = e3cVar;
        }
    }
}
