// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mgh extends zoh {
    private static final mgh zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        mgh mghVar = new mgh();
        zzb = mghVar;
        zoh.e(mgh.class, mghVar);
    }

    public static kgh l() {
        return (kgh) zzb.j();
    }

    public static /* synthetic */ void m(mgh mghVar, String str) {
        str.getClass();
        mghVar.zzd |= 1;
        mghVar.zze = str;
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
            return new mgh();
        }
        if (i2 == 4) {
            return new kgh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
