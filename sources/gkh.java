// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gkh extends zoh {
    private static final gkh zzb;
    private int zzd;
    private String zze = "";
    private hph zzf;
    private hph zzg;
    private boolean zzh;

    static {
        gkh gkhVar = new gkh();
        zzb = gkhVar;
        zoh.e(gkh.class, gkhVar);
    }

    public gkh() {
        vqh vqhVar = vqh.d;
        this.zzf = vqhVar;
        this.zzg = vqhVar;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", ihh.class, "zzg", mgh.class, "zzh"});
        }
        if (i2 == 3) {
            return new gkh();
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
