// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cmf extends cqf {
    private static final cmf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private kqf zzg;
    private kqf zzh;
    private int zzi;

    static {
        cmf cmfVar = new cmf();
        zzb = cmfVar;
        cqf.e(cmf.class, cmfVar);
    }

    public cmf() {
        yrf yrfVar = yrf.d;
        this.zzg = yrfVar;
        this.zzh = yrfVar;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", gl2.y, "zzf", jj5.y, "zzg", phf.class, "zzh", phf.class, "zzi", gl2.r});
        }
        if (i2 == 3) {
            return new cmf();
        }
        if (i2 == 4) {
            return new dkf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
