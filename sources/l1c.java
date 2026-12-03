// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum l1c extends p2c {
    public l1c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.k("--")) {
            zzbVar.n.s();
            zzbVar.c = p2c.i0;
        } else if (jl1Var.l("DOCTYPE")) {
            zzbVar.c = p2c.o0;
        } else if (jl1Var.k("[CDATA[")) {
            zzbVar.e();
            zzbVar.c = p2c.E0;
        } else {
            zzbVar.m(this);
            zzbVar.a(p2c.g0);
        }
    }
}
