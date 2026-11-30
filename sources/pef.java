// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pef extends imf {
    private static final pef zzb;
    private int zzd;
    private int zze;

    static {
        pef pefVar = new pef();
        zzb = pefVar;
        imf.e(pef.class, pefVar);
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", w9f.s});
        }
        if (i2 == 3) {
            return new pef();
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
