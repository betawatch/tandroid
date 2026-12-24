// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ftf extends xxf {
    private static final ftf zzb;
    private int zzd;
    private String zze = "";
    private fyf zzf;
    private fyf zzg;
    private boolean zzh;

    static {
        ftf ftfVar = new ftf();
        zzb = ftfVar;
        xxf.e(ftf.class, ftfVar);
    }

    public ftf() {
        tzf tzfVar = tzf.d;
        this.zzf = tzfVar;
        this.zzg = tzfVar;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", hqf.class, "zzg", kpf.class, "zzh"});
        }
        if (i2 == 3) {
            return new ftf();
        }
        if (i2 == 4) {
            return new yrf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
