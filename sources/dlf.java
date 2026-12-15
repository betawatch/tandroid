// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dlf extends buf {
    private static final dlf zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private long zzg;

    static {
        dlf dlfVar = new dlf();
        zzb = dlfVar;
        buf.e(dlf.class, dlfVar);
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001စ\u0000\u0002:\u0000\u00035\u0000\u00048\u0000", new Object[]{"zzf", "zze", "zzd", "zzg"});
        }
        if (i2 == 3) {
            return new dlf();
        }
        if (i2 == 4) {
            return new boe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
