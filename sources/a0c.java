// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum a0c extends p2c {
    public a0c() {
        super("TagName", 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r0 = jl1.c(r2, r14.h, r0, r3 - r0);
     */
    @Override // p2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char c;
        jl1Var.b();
        int i = jl1Var.e;
        int i2 = jl1Var.c;
        char[] cArr = jl1Var.a;
        while (true) {
            int i3 = jl1Var.e;
            if (i3 >= i2 || (c = cArr[i3]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            } else {
                jl1Var.e = i3 + 1;
            }
        }
        String str = "";
        zzbVar.i.y(str);
        char d = jl1Var.d();
        if (d == 0) {
            zzbVar.i.y(p2c.J0);
            return;
        }
        if (d != ' ') {
            if (d == '/') {
                zzbVar.c = p2c.f0;
                return;
            }
            k0c k0cVar = p2c.a;
            if (d == '>') {
                zzbVar.k();
                zzbVar.c = k0cVar;
                return;
            }
            if (d == 65535) {
                zzbVar.l(this);
                zzbVar.c = k0cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                uzb uzbVar = zzbVar.i;
                uzbVar.getClass();
                uzbVar.y(String.valueOf(d));
                return;
            }
        }
        zzbVar.c = p2c.X;
    }
}
