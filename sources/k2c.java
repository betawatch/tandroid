// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum k2c extends p2c {
    public k2c() {
        super("CdataSection", 66);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        String c;
        StringBuilder sb = zzbVar.h;
        String[] strArr = jl1Var.h;
        char[] cArr = jl1Var.a;
        int p = jl1Var.p("]]>");
        if (p != -1) {
            c = jl1.c(cArr, strArr, jl1Var.e, p);
            jl1Var.e += p;
        } else {
            jl1Var.b();
            int i = jl1Var.e;
            c = jl1.c(cArr, strArr, i, jl1Var.c - i);
            jl1Var.e = jl1Var.c;
        }
        sb.append(c);
        if (jl1Var.k("]]>") || jl1Var.j()) {
            String sb2 = sb.toString();
            nzb nzbVar = new nzb(5, (byte) 2);
            nzbVar.e = sb2;
            zzbVar.g(nzbVar);
            zzbVar.c = p2c.a;
        }
    }
}
