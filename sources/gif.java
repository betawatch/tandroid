// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gif extends cqf {
    private static final gif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private fqf zzg;
    private fqf zzh;
    private kqf zzi;
    private kqf zzj;
    private int zzk;

    static {
        gif gifVar = new gif();
        zzb = gifVar;
        cqf.e(gif.class, gifVar);
    }

    public gif() {
        dqf dqfVar = dqf.d;
        this.zzg = dqfVar;
        this.zzh = dqfVar;
        yrf yrfVar = yrf.d;
        this.zzi = yrfVar;
        this.zzj = yrfVar;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", qdf.s, "zzg", "zzh", "zzi", "zzj", "zzk", gl2.r});
        }
        if (i2 == 3) {
            return new gif();
        }
        if (i2 == 4) {
            return new cke(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
