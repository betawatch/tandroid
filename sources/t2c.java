// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum t2c extends f4c {
    public t2c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        x2c x2cVar = f4c.d0;
        if (d == 0) {
            p1cVar.m(this);
            p1cVar.i.v((char) 65533);
            p1cVar.c = x2cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                p1cVar.c = f4c.b0;
                return;
            }
            if (d != '`') {
                a2c a2cVar = f4c.a;
                if (d == 65535) {
                    p1cVar.l(this);
                    p1cVar.k();
                    p1cVar.c = a2cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    jl1Var.q();
                    p1cVar.c = x2cVar;
                    return;
                }
                if (d == '\'') {
                    p1cVar.c = f4c.c0;
                    return;
                }
                switch (d) {
                    case rt7.w0 /* 60 */:
                    case rt7.x0 /* 61 */:
                        break;
                    case rt7.y0 /* 62 */:
                        p1cVar.m(this);
                        p1cVar.k();
                        p1cVar.c = a2cVar;
                        break;
                    default:
                        jl1Var.q();
                        p1cVar.c = x2cVar;
                        break;
                }
                return;
            }
            p1cVar.m(this);
            p1cVar.i.v(d);
            p1cVar.c = x2cVar;
        }
    }
}
