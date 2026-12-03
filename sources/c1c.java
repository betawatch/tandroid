// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum c1c extends p2c {
    public c1c() {
        super("AfterAttributeName", 35);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        b1c b1cVar = p2c.Y;
        if (d == 0) {
            zzbVar.m(this);
            zzbVar.i.u((char) 65533);
            zzbVar.c = b1cVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    zzbVar.c = p2c.f0;
                    return;
                }
                k0c k0cVar = p2c.a;
                if (d == 65535) {
                    zzbVar.l(this);
                    zzbVar.c = k0cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case ds7.w0 /* 60 */:
                        break;
                    case ds7.x0 /* 61 */:
                        zzbVar.c = p2c.a0;
                        break;
                    case ds7.y0 /* 62 */:
                        zzbVar.k();
                        zzbVar.c = k0cVar;
                        break;
                    default:
                        zzbVar.i.A();
                        jl1Var.q();
                        zzbVar.c = b1cVar;
                        break;
                }
                return;
            }
            zzbVar.m(this);
            zzbVar.i.A();
            zzbVar.i.u(d);
            zzbVar.c = b1cVar;
        }
    }
}
