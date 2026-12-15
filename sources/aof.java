// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class aof extends luf {
    private static final aof zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        aof aofVar = new aof();
        zzb = aofVar;
        luf.e(aof.class, aofVar);
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006ဆ\u0005", new Object[]{"zzd", "zze", "zzf", ule.r, "zzg", "zzh", "zzi", elf.r, "zzj"});
        }
        if (i2 == 3) {
            return new aof();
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
