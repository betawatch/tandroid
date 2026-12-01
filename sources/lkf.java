// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class lkf extends dpf {
    private static final lkf zzb;
    private int zzd;
    private String zze = "";
    private lpf zzf;
    private lpf zzg;
    private boolean zzh;

    static {
        lkf lkfVar = new lkf();
        zzb = lkfVar;
        dpf.e(lkf.class, lkfVar);
    }

    public lkf() {
        zqf zqfVar = zqf.d;
        this.zzf = zqfVar;
        this.zzg = zqfVar;
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", nhf.class, "zzg", qgf.class, "zzh"});
        }
        if (i2 == 3) {
            return new lkf();
        }
        if (i2 == 4) {
            return new ejf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
