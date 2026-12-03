// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum u1c extends p2c {
    public u1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        qzb qzbVar = zzbVar.m;
        boolean o = jl1Var.o();
        v1c v1cVar = p2c.q0;
        if (o) {
            qzbVar.s();
            zzbVar.c = v1cVar;
            return;
        }
        char d = jl1Var.d();
        if (d == 0) {
            zzbVar.m(this);
            qzbVar.s();
            qzbVar.e.append((char) 65533);
            zzbVar.c = v1cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                zzbVar.l(this);
                qzbVar.s();
                zzbVar.j();
                zzbVar.c = p2c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            qzbVar.s();
            qzbVar.e.append(d);
            zzbVar.c = v1cVar;
        }
    }
}
