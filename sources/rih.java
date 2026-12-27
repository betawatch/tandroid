// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rih extends oqh {
    private static final rih zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private rqh zzg;
    private rqh zzh;
    private wqh zzi;
    private wqh zzj;
    private int zzk;

    static {
        rih rihVar = new rih();
        zzb = rihVar;
        oqh.e(rih.class, rihVar);
    }

    public rih() {
        pqh pqhVar = pqh.d;
        this.zzg = pqhVar;
        this.zzh = pqhVar;
        ksh kshVar = ksh.d;
        this.zzi = kshVar;
        this.zzj = kshVar;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", wph.s, "zzg", "zzh", "zzi", "zzj", "zzk", ju7.n});
        }
        if (i2 == 3) {
            return new rih();
        }
        if (i2 == 4) {
            return new pkg(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
