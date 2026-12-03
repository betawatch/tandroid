// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum k0c extends p2c {
    public k0c() {
        super("Data", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        r6 = jl1.c(r3, r8.h, r0, r4 - r0);
     */
    @Override // p2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char c;
        char i = jl1Var.i();
        if (i == 0) {
            zzbVar.m(this);
            zzbVar.f(jl1Var.d());
            return;
        }
        if (i == '&') {
            zzbVar.a(p2c.b);
            return;
        }
        if (i == '<') {
            zzbVar.a(p2c.h);
            return;
        }
        if (i == 65535) {
            zzbVar.g(new rzb());
            return;
        }
        jl1Var.b();
        int i2 = jl1Var.e;
        int i3 = jl1Var.c;
        char[] cArr = jl1Var.a;
        while (true) {
            int i4 = jl1Var.e;
            if (i4 >= i3 || (c = cArr[i4]) == '&' || c == '<' || c == 0) {
                break;
            } else {
                jl1Var.e = i4 + 1;
            }
        }
        String str = "";
        zzbVar.h(str);
    }
}
