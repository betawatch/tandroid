// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hmf extends isf {
    private static final hmf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        hmf hmfVar = new hmf();
        zzb = hmfVar;
        isf.e(hmf.class, hmfVar);
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new hmf();
        }
        if (i2 == 4) {
            return new ime(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
