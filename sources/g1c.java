// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum g1c extends p2c {
    public g1c() {
        super("Rcdata", 2);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i == 0) {
            zzbVar.m(this);
            jl1Var.a();
            zzbVar.f((char) 65533);
        } else {
            if (i == '&') {
                zzbVar.a(p2c.d);
                return;
            }
            if (i == '<') {
                zzbVar.a(p2c.s);
            } else if (i != 65535) {
                zzbVar.h(jl1Var.g('&', '<', 0));
            } else {
                zzbVar.g(new rzb());
            }
        }
    }
}
