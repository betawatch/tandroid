// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class chh extends zoh {
    private static final chh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private cph zzg;
    private cph zzh;
    private hph zzi;
    private hph zzj;
    private int zzk;

    static {
        chh chhVar = new chh();
        zzb = chhVar;
        zoh.e(chh.class, chhVar);
    }

    public chh() {
        aph aphVar = aph.d;
        this.zzg = aphVar;
        this.zzh = aphVar;
        vqh vqhVar = vqh.d;
        this.zzi = vqhVar;
        this.zzj = vqhVar;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", hoh.s, "zzg", "zzh", "zzi", "zzj", "zzk", vt7.n});
        }
        if (i2 == 3) {
            return new chh();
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
