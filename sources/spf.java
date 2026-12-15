// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class spf extends luf {
    private static final spf zzb;
    private int zzd;
    private String zze = "";
    private tuf zzf;
    private tuf zzg;
    private boolean zzh;

    static {
        spf spfVar = new spf();
        zzb = spfVar;
        luf.e(spf.class, spfVar);
    }

    public spf() {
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
            return new iwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", umf.class, "zzg", xlf.class, "zzh"});
        }
        if (i2 == 3) {
            return new spf();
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
