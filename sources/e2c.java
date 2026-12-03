// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum e2c extends p2c {
    public e2c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            zzbVar.c = p2c.z0;
            return;
        }
        if (d == '\"') {
            zzbVar.m(this);
            zzbVar.c = p2c.A0;
            return;
        }
        if (d == '\'') {
            zzbVar.m(this);
            zzbVar.c = p2c.B0;
            return;
        }
        k0c k0cVar = p2c.a;
        if (d == '>') {
            zzbVar.m(this);
            zzbVar.j();
            zzbVar.c = k0cVar;
        } else if (d != 65535) {
            zzbVar.m(this);
            zzbVar.j();
        } else {
            zzbVar.l(this);
            zzbVar.j();
            zzbVar.c = k0cVar;
        }
    }
}
