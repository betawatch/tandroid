// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iih extends zoh {
    private static final iih zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        iih iihVar = new iih();
        zzb = iihVar;
        zoh.e(iih.class, iihVar);
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new iih();
        }
        if (i2 == 4) {
            return new ajg(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
