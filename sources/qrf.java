// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qrf extends xxf {
    private static final qrf zzb;
    private int zzd;
    private long zze;
    private dyf zzf;
    private dyf zzg;

    static {
        qrf qrfVar = new qrf();
        zzb = qrfVar;
        xxf.e(qrf.class, qrfVar);
    }

    public qrf() {
        bzf bzfVar = bzf.d;
        this.zzf = bzfVar;
        this.zzg = bzfVar;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new qrf();
        }
        if (i2 == 4) {
            return new xre(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
