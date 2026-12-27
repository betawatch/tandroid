// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cwg extends jcg {
    private static final cwg zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        cwg cwgVar = new cwg();
        zzb = cwgVar;
        jcg.k(cwg.class, cwgVar);
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new cwg();
        }
        if (i2 == 4) {
            return new lzf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
