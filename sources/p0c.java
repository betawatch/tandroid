// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum p0c extends p2c {
    public p0c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            zzbVar.l(this);
            zzbVar.c = p2c.a;
            return;
        }
        char d = jl1Var.d();
        n0c n0cVar = p2c.L;
        if (d == 0) {
            zzbVar.m(this);
            zzbVar.f((char) 65533);
            zzbVar.c = n0cVar;
        } else {
            if (d == '-') {
                zzbVar.f(d);
                return;
            }
            if (d == '<') {
                zzbVar.c = p2c.O;
            } else if (d != '>') {
                zzbVar.f(d);
                zzbVar.c = n0cVar;
            } else {
                zzbVar.f(d);
                zzbVar.c = p2c.f;
            }
        }
    }
}
