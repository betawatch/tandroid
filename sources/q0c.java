// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum q0c extends p2c {
    public q0c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            zzbVar.e();
            zzbVar.h.append(jl1Var.i());
            zzbVar.h("<" + jl1Var.i());
            zzbVar.a(p2c.R);
            return;
        }
        if (jl1Var.m('/')) {
            zzbVar.e();
            zzbVar.a(p2c.P);
        } else {
            zzbVar.f('<');
            zzbVar.c = p2c.L;
        }
    }
}
