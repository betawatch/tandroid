// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bgf extends imf {
    private static final bgf zzb;
    private int zzd;
    private long zze;
    private omf zzf;
    private omf zzg;

    static {
        bgf bgfVar = new bgf();
        zzb = bgfVar;
        imf.e(bgf.class, bgfVar);
    }

    public bgf() {
        mnf mnfVar = mnf.d;
        this.zzf = mnfVar;
        this.zzg = mnfVar;
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new bgf();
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
