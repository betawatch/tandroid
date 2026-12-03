// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum i1c extends p2c {
    public i1c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        a1c a1cVar = p2c.X;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            zzbVar.c = a1cVar;
            return;
        }
        if (d == '/') {
            zzbVar.c = p2c.f0;
            return;
        }
        k0c k0cVar = p2c.a;
        if (d == '>') {
            zzbVar.k();
            zzbVar.c = k0cVar;
        } else if (d == 65535) {
            zzbVar.l(this);
            zzbVar.c = k0cVar;
        } else {
            zzbVar.m(this);
            jl1Var.q();
            zzbVar.c = a1cVar;
        }
    }
}
