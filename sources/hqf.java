// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hqf extends luf {
    private static final hqf zzb;
    private int zzd;
    private int zze;
    private tuf zzf;
    private tuf zzg;
    private int zzh;

    static {
        hqf hqfVar = new hqf();
        zzb = hqfVar;
        luf.e(hqf.class, hqfVar);
    }

    public hqf() {
        hwf hwfVar = hwf.d;
        this.zzf = hwfVar;
        this.zzg = hwfVar;
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", utf.x, "zzf", nof.class, "zzg", nof.class, "zzh"});
        }
        if (i2 == 3) {
            return new hqf();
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
