// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mch extends zoh {
    private static final dph zzb = new udf();
    private static final mch zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private cph zzh = aph.d;

    static {
        mch mchVar = new mch();
        zzd = mchVar;
        zoh.e(mch.class, mchVar);
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", tfh.H});
        }
        if (i2 == 3) {
            return new mch();
        }
        if (i2 == 4) {
            return new ajg(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
