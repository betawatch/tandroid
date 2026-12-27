// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fih extends zoh {
    private static final fih zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        fih fihVar = new fih();
        zzb = fihVar;
        zoh.e(fih.class, fihVar);
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", jgg.r, "zzf", "zzg", qr5.y});
        }
        if (i2 == 3) {
            return new fih();
        }
        if (i2 == 4) {
            return new ajg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = zohVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
