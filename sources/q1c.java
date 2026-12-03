// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum q1c extends p2c {
    public q1c() {
        super("CommentEnd", 48);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        pzb pzbVar = zzbVar.n;
        char d = jl1Var.d();
        o1c o1cVar = p2c.k0;
        if (d == 0) {
            zzbVar.m(this);
            StringBuilder sb = pzbVar.e;
            sb.append("--");
            sb.append((char) 65533);
            zzbVar.c = o1cVar;
            return;
        }
        if (d == '!') {
            zzbVar.m(this);
            zzbVar.c = p2c.n0;
            return;
        }
        if (d == '-') {
            zzbVar.m(this);
            pzbVar.e.append('-');
            return;
        }
        k0c k0cVar = p2c.a;
        if (d == '>') {
            zzbVar.i();
            zzbVar.c = k0cVar;
        } else if (d == 65535) {
            zzbVar.l(this);
            zzbVar.i();
            zzbVar.c = k0cVar;
        } else {
            zzbVar.m(this);
            StringBuilder sb2 = pzbVar.e;
            sb2.append("--");
            sb2.append(d);
            zzbVar.c = o1cVar;
        }
    }
}
