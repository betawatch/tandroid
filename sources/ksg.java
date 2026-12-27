// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ksg extends jcg {
    private static final ksg zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        ksg ksgVar = new ksg();
        zzb = ksgVar;
        jcg.k(ksg.class, ksgVar);
    }

    public static void o(ksg ksgVar, iug iugVar) {
        ksgVar.zzh = iugVar.a;
        ksgVar.zzd |= 2;
    }

    public static /* synthetic */ void p(ksg ksgVar, kyg kygVar) {
        ksgVar.zzf = kygVar;
        ksgVar.zze = 4;
    }

    public static /* synthetic */ void q(ksg ksgVar, i1h i1hVar) {
        ksgVar.zzf = i1hVar;
        ksgVar.zze = 3;
    }

    public static /* synthetic */ void r(ksg ksgVar, int i) {
        ksgVar.zzg = i - 1;
        ksgVar.zzd |= 1;
    }

    public static srg s() {
        return (srg) zzb.f();
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", f1g.c, qwg.class, i1h.class, kyg.class, "zzh", f1g.e});
        }
        if (i2 == 3) {
            return new ksg();
        }
        if (i2 == 4) {
            return new srg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final kyg n() {
        return this.zze == 4 ? (kyg) this.zzf : kyg.o();
    }
}
