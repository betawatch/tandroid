// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum t1c extends p2c {
    public t1c() {
        super("Doctype", 50);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        u1c u1cVar = p2c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            zzbVar.c = u1cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                zzbVar.m(this);
                zzbVar.c = u1cVar;
                return;
            }
            zzbVar.l(this);
        }
        zzbVar.m(this);
        zzbVar.m.s();
        zzbVar.j();
        zzbVar.c = p2c.a;
    }
}
