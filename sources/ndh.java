// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ndh extends zoh {
    private static final ndh zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        ndh ndhVar = new ndh();
        zzb = ndhVar;
        zoh.e(ndh.class, ndhVar);
    }

    public static kdh l() {
        return (kdh) zzb.j();
    }

    public static /* synthetic */ void m(ndh ndhVar, String str) {
        str.getClass();
        ndhVar.zzd |= 1;
        ndhVar.zze = str;
    }

    public static /* synthetic */ void n(ndh ndhVar, String str) {
        str.getClass();
        ndhVar.zzd |= 2;
        ndhVar.zzf = str;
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
            return new ndh();
        }
        if (i2 == 4) {
            return new kdh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
