// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gof extends luf {
    private static final gof zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        gof gofVar = new gof();
        zzb = gofVar;
        luf.e(gof.class, gofVar);
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            yef yefVar = yef.w;
            return new iwf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", yefVar, "zzj", yefVar, "zzk"});
        }
        if (i2 == 3) {
            return new gof();
        }
        if (i2 == 4) {
            return new loe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
