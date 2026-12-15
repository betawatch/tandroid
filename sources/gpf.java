// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gpf extends luf {
    private static final gpf zzb;
    private int zzd;
    private tuf zze;
    private tuf zzf;
    private vpf zzg;

    static {
        gpf gpfVar = new gpf();
        zzb = gpfVar;
        luf.e(gpf.class, gpfVar);
    }

    public gpf() {
        hwf hwfVar = hwf.d;
        this.zze = hwfVar;
        this.zzf = hwfVar;
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", eqf.class, "zzf", slf.class, "zzg"});
        }
        if (i2 == 3) {
            return new gpf();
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
