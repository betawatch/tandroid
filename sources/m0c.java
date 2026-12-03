// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum m0c extends p2c {
    public m0c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (!jl1Var.m('-')) {
            zzbVar.c = p2c.f;
        } else {
            zzbVar.f('-');
            zzbVar.a(p2c.N);
        }
    }
}
