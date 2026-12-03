// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum b1c extends p2c {
    public b1c() {
        super("AttributeName", 34);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        String h = jl1Var.h(p2c.H0);
        uzb uzbVar = zzbVar.i;
        String str = uzbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        uzbVar.g = h;
        char d = jl1Var.d();
        if (d == 0) {
            zzbVar.m(this);
            zzbVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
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
                            zzbVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            zzbVar.m(this);
            zzbVar.i.u(d);
            return;
        }
        zzbVar.c = p2c.Z;
    }
}
