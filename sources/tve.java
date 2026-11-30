// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tve extends p9e {
    private static final tve zzb;
    private int zzd;
    private nae zze = cie.e;
    private String zzf = "";
    private boolean zzg;

    static {
        tve tveVar = new tve();
        zzb = tveVar;
        p9e.k(tve.class, tveVar);
    }

    public static /* synthetic */ void n(tve tveVar, boolean z) {
        tveVar.zzd |= 2;
        tveVar.zzg = z;
    }

    public static tve o() {
        return zzb;
    }

    @Override // p9e
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iie(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", jve.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new tve();
        }
        if (i2 == 4) {
            return new tue(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
