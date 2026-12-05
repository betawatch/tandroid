// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum r2c extends f4c {
    public r2c() {
        super("AttributeName", 34);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        String h = jl1Var.h(f4c.H0);
        k1c k1cVar = p1cVar.i;
        String str = k1cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        k1cVar.g = h;
        char d = jl1Var.d();
        if (d == 0) {
            p1cVar.m(this);
            p1cVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    p1cVar.c = f4c.f0;
                    return;
                }
                a2c a2cVar = f4c.a;
                if (d == 65535) {
                    p1cVar.l(this);
                    p1cVar.c = a2cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case rt7.w0 /* 60 */:
                            break;
                        case rt7.x0 /* 61 */:
                            p1cVar.c = f4c.a0;
                            break;
                        case rt7.y0 /* 62 */:
                            p1cVar.k();
                            p1cVar.c = a2cVar;
                            break;
                        default:
                            p1cVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            p1cVar.m(this);
            p1cVar.i.u(d);
            return;
        }
        p1cVar.c = f4c.Z;
    }
}
