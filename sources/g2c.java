// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum g2c extends p2c {
    public g2c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        qzb qzbVar = zzbVar.m;
        char d = jl1Var.d();
        if (d == 0) {
            zzbVar.m(this);
            qzbVar.g.append((char) 65533);
            return;
        }
        if (d == '\"') {
            zzbVar.c = p2c.C0;
            return;
        }
        k0c k0cVar = p2c.a;
        if (d == '>') {
            zzbVar.m(this);
            zzbVar.j();
            zzbVar.c = k0cVar;
        } else {
            if (d != 65535) {
                qzbVar.g.append(d);
                return;
            }
            zzbVar.l(this);
            zzbVar.j();
            zzbVar.c = k0cVar;
        }
    }
}
