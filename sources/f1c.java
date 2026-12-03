// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum f1c extends p2c {
    public f1c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        String g = jl1Var.g(p2c.F0);
        int length = g.length();
        uzb uzbVar = zzbVar.i;
        if (length > 0) {
            uzbVar.w(g);
        } else {
            uzbVar.j = true;
        }
        char d = jl1Var.d();
        if (d == 0) {
            zzbVar.m(this);
            zzbVar.i.v((char) 65533);
            return;
        }
        if (d == 65535) {
            zzbVar.l(this);
            zzbVar.c = p2c.a;
            return;
        }
        if (d != '&') {
            if (d != '\'') {
                zzbVar.i.v(d);
                return;
            } else {
                zzbVar.c = p2c.e0;
                return;
            }
        }
        int[] c = zzbVar.c('\'', true);
        uzb uzbVar2 = zzbVar.i;
        if (c != null) {
            uzbVar2.x(c);
        } else {
            uzbVar2.v('&');
        }
    }
}
