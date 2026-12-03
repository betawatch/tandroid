// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum n2c extends p2c {
    public n2c() {
        super("TagOpen", 7);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i == '!') {
            zzbVar.a(p2c.h0);
            return;
        }
        if (i == '/') {
            zzbVar.a(p2c.n);
            return;
        }
        if (i == '?') {
            zzbVar.a(p2c.g0);
            return;
        }
        if (jl1Var.o()) {
            zzbVar.d(true);
            zzbVar.c = p2c.r;
        } else {
            zzbVar.m(this);
            zzbVar.f('<');
            zzbVar.c = p2c.a;
        }
    }
}
