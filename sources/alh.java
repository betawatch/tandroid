// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class alh extends zoh {
    private static final alh zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;

    static {
        alh alhVar = new alh();
        zzb = alhVar;
        zoh.e(alh.class, alhVar);
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", nch.H, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new alh();
        }
        if (i2 == 4) {
            return new zih(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
