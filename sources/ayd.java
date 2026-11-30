// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ayd extends p9e {
    private static final ayd zzb;
    private int zzd;
    private String zze = "";

    static {
        ayd aydVar = new ayd();
        zzb = aydVar;
        p9e.k(ayd.class, aydVar);
    }

    @Override // p9e
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iie(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ayd();
        }
        if (i2 == 4) {
            return new rwd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
