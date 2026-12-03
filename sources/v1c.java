// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum v1c extends p2c {
    public v1c() {
        super("DoctypeName", 52);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        qzb qzbVar = zzbVar.m;
        if (jl1Var.o()) {
            qzbVar.e.append(jl1Var.e());
            return;
        }
        char d = jl1Var.d();
        if (d == 0) {
            zzbVar.m(this);
            qzbVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            k0c k0cVar = p2c.a;
            if (d == '>') {
                zzbVar.j();
                zzbVar.c = k0cVar;
                return;
            } else if (d == 65535) {
                zzbVar.l(this);
                zzbVar.j();
                zzbVar.c = k0cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                qzbVar.e.append(d);
                return;
            }
        }
        zzbVar.c = p2c.r0;
    }
}
