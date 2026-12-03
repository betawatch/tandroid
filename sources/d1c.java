// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum d1c extends p2c {
    public d1c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        h1c h1cVar = p2c.d0;
        if (d == 0) {
            zzbVar.m(this);
            zzbVar.i.v((char) 65533);
            zzbVar.c = h1cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                zzbVar.c = p2c.b0;
                return;
            }
            if (d != '`') {
                k0c k0cVar = p2c.a;
                if (d == 65535) {
                    zzbVar.l(this);
                    zzbVar.k();
                    zzbVar.c = k0cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    jl1Var.q();
                    zzbVar.c = h1cVar;
                    return;
                }
                if (d == '\'') {
                    zzbVar.c = p2c.c0;
                    return;
                }
                switch (d) {
                    case ds7.w0 /* 60 */:
                    case ds7.x0 /* 61 */:
                        break;
                    case ds7.y0 /* 62 */:
                        zzbVar.m(this);
                        zzbVar.k();
                        zzbVar.c = k0cVar;
                        break;
                    default:
                        jl1Var.q();
                        zzbVar.c = h1cVar;
                        break;
                }
                return;
            }
            zzbVar.m(this);
            zzbVar.i.v(d);
            zzbVar.c = h1cVar;
        }
    }
}
