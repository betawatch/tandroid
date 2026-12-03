// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum i0c extends p2c {
    public i0c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            zzbVar.d(false);
            zzbVar.c = p2c.I;
        } else {
            zzbVar.h("</");
            zzbVar.c = p2c.f;
        }
    }
}
