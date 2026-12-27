// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ujh extends zoh {
    private static final ujh zzb;
    private int zzd;
    private hph zze;
    private hph zzf;
    private jkh zzg;

    static {
        ujh ujhVar = new ujh();
        zzb = ujhVar;
        zoh.e(ujh.class, ujhVar);
    }

    public ujh() {
        vqh vqhVar = vqh.d;
        this.zze = vqhVar;
        this.zzf = vqhVar;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", skh.class, "zzf", hgh.class, "zzg"});
        }
        if (i2 == 3) {
            return new ujh();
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
