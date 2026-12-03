// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
            return new zrf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", hl2.y, "zzf", lj5.y, "zzg", phf.class, "zzh", phf.class, "zzi", hl2.r});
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
