// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ppf extends luf {
    private static final ppf zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private tuf zzg = hwf.d;

    static {
        ppf ppfVar = new ppf();
        zzb = ppfVar;
        luf.e(ppf.class, ppfVar);
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", spf.class});
        }
        if (i2 == 3) {
            return new ppf();
        }
        if (i2 == 4) {
            return new lof(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
