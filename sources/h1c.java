// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum h1c extends p2c {
    public h1c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        String h = jl1Var.h(p2c.I0);
        if (h.length() > 0) {
            zzbVar.i.w(h);
        }
        char d = jl1Var.d();
        if (d == 0) {
            zzbVar.m(this);
            zzbVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                k0c k0cVar = p2c.a;
                if (d == 65535) {
                    zzbVar.l(this);
                    zzbVar.c = k0cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = zzbVar.c('>', true);
                        uzb uzbVar = zzbVar.i;
                        if (c != null) {
                            uzbVar.x(c);
                            return;
                        } else {
                            uzbVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case ds7.w0 /* 60 */:
                            case ds7.x0 /* 61 */:
                                break;
                            case ds7.y0 /* 62 */:
                                zzbVar.k();
                                zzbVar.c = k0cVar;
                                break;
                            default:
                                zzbVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            zzbVar.m(this);
            zzbVar.i.v(d);
            return;
        }
        zzbVar.c = p2c.X;
    }
}
