// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum h0c extends p2c {
    public h0c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d == '!') {
            zzbVar.h("<!");
            zzbVar.c = p2c.J;
        } else if (d == '/') {
            zzbVar.e();
            zzbVar.c = p2c.H;
        } else {
            zzbVar.h("<");
            jl1Var.q();
            zzbVar.c = p2c.f;
        }
    }
}
