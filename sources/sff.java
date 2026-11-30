// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sff extends imf {
    private static final sff zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        sff sffVar = new sff();
        zzb = sffVar;
        imf.e(sff.class, sffVar);
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new sff();
        }
        if (i2 == 4) {
            return new ige(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
