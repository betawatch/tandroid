// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kyg extends jcg {
    private static final kyg zzb;
    private int zzd;
    private hdg zze = ukg.e;
    private String zzf = "";
    private boolean zzg;

    static {
        kyg kygVar = new kyg();
        zzb = kygVar;
        jcg.k(kyg.class, kygVar);
    }

    public static /* synthetic */ void n(kyg kygVar, boolean z) {
        kygVar.zzd |= 2;
        kygVar.zzg = z;
    }

    public static kyg o() {
        return zzb;
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", ayg.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new kyg();
        }
        if (i2 == 4) {
            return new kxg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
