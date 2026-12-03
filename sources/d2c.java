// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum d2c extends p2c {
    public d2c() {
        super("BetweenDoctypePublicAndSystemIdentifiers", 59);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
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
            zzbVar.j();
            zzbVar.c = k0cVar;
        } else if (d != 65535) {
            zzbVar.m(this);
            zzbVar.c = p2c.D0;
        } else {
            zzbVar.l(this);
            zzbVar.j();
            zzbVar.c = k0cVar;
        }
    }
}
