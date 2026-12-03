// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum d0c extends p2c {
    public d0c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(zzb zzbVar, jl1 jl1Var) {
        zzbVar.h("</".concat(zzbVar.h.toString()));
        jl1Var.q();
        zzbVar.c = p2c.c;
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            String e = jl1Var.e();
            zzbVar.i.y(e);
            zzbVar.h.append(e);
            return;
        }
        char d = jl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (zzbVar.n()) {
                zzbVar.c = p2c.X;
                return;
            } else {
                e(zzbVar, jl1Var);
                return;
            }
        }
        if (d == '/') {
            if (zzbVar.n()) {
                zzbVar.c = p2c.f0;
                return;
            } else {
                e(zzbVar, jl1Var);
                return;
            }
        }
        if (d != '>') {
            e(zzbVar, jl1Var);
        } else if (!zzbVar.n()) {
            e(zzbVar, jl1Var);
        } else {
            zzbVar.k();
            zzbVar.c = p2c.a;
        }
    }
}
