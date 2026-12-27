// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nlh extends zoh {
    private static final nlh zzb;
    private int zzd;
    private String zze = "";
    private long zzf;
    private long zzg;
    private olh zzh;

    static {
        nlh nlhVar = new nlh();
        zzb = nlhVar;
        zoh.e(nlh.class, nlhVar);
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new nlh();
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
