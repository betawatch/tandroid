// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pff extends imf {
    private static final pff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        pff pffVar = new pff();
        zzb = pffVar;
        imf.e(pff.class, pffVar);
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", og5.s, "zzf", "zzg", pmf.F});
        }
        if (i2 == 3) {
            return new pff();
        }
        if (i2 == 4) {
            return new ige(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = imfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
