// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum c1c extends q2c {
    public c1c() {
        super("AttributeName", 34);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        String h = jl1Var.h(q2c.H0);
        vzb vzbVar = a0cVar.i;
        String str = vzbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        vzbVar.g = h;
        char d = jl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    a0cVar.c = q2c.f0;
                    return;
                }
                l0c l0cVar = q2c.a;
                if (d == 65535) {
                    a0cVar.l(this);
                    a0cVar.c = l0cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case es7.w0 /* 60 */:
                            break;
                        case es7.x0 /* 61 */:
                            a0cVar.c = q2c.a0;
                            break;
                        case es7.y0 /* 62 */:
                            a0cVar.k();
                            a0cVar.c = l0cVar;
                            break;
                        default:
                            a0cVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            a0cVar.m(this);
            a0cVar.i.u(d);
            return;
        }
        a0cVar.c = q2c.Z;
    }
}
