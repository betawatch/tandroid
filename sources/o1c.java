// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum o1c extends p2c {
    public o1c() {
        super("Comment", 46);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        pzb pzbVar = zzbVar.n;
        char i = jl1Var.i();
        if (i == 0) {
            zzbVar.m(this);
            jl1Var.a();
            pzbVar.e.append((char) 65533);
        } else if (i == '-') {
            zzbVar.a(p2c.l0);
        } else {
            if (i != 65535) {
                pzbVar.e.append(jl1Var.g('-', 0));
                return;
            }
            zzbVar.l(this);
            zzbVar.i();
            zzbVar.c = p2c.a;
        }
    }
}
