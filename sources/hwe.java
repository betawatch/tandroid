// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class hwe extends mce {
    private static final hwe zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        hwe hweVar = new hwe();
        zzb = hweVar;
        mce.k(hwe.class, hweVar);
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new hwe();
        }
        if (i2 == 4) {
            return new nzd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
