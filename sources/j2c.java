// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum j2c extends p2c {
    public j2c() {
        super("BogusDoctype", 65);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        k0c k0cVar = p2c.a;
        if (d == '>') {
            zzbVar.j();
            zzbVar.c = k0cVar;
        } else {
            if (d != 65535) {
                return;
            }
            zzbVar.j();
            zzbVar.c = k0cVar;
        }
    }
}
