// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum e1c extends q2c {
    public e1c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        i1c i1cVar = q2c.d0;
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.i.v((char) 65533);
            a0cVar.c = i1cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                a0cVar.c = q2c.b0;
                return;
            }
            if (d != '`') {
                l0c l0cVar = q2c.a;
                if (d == 65535) {
                    a0cVar.l(this);
                    a0cVar.k();
                    a0cVar.c = l0cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    jl1Var.q();
                    a0cVar.c = i1cVar;
                    return;
                }
                if (d == '\'') {
                    a0cVar.c = q2c.c0;
                    return;
                }
                switch (d) {
                    case es7.w0 /* 60 */:
                    case es7.x0 /* 61 */:
                        break;
                    case es7.y0 /* 62 */:
                        a0cVar.m(this);
                        a0cVar.k();
                        a0cVar.c = l0cVar;
                        break;
                    default:
                        jl1Var.q();
                        a0cVar.c = i1cVar;
                        break;
                }
                return;
            }
            a0cVar.m(this);
            a0cVar.i.v(d);
            a0cVar.c = i1cVar;
        }
    }
}
