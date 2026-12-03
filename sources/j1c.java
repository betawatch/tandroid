// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum j1c extends p2c {
    public j1c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        k0c k0cVar = p2c.a;
        if (d == '>') {
            zzbVar.i.l = true;
            zzbVar.k();
            zzbVar.c = k0cVar;
        } else if (d == 65535) {
            zzbVar.l(this);
            zzbVar.c = k0cVar;
        } else {
            zzbVar.m(this);
            jl1Var.q();
            zzbVar.c = p2c.X;
        }
    }
}
