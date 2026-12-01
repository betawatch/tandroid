// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dlf extends dpf {
    private static final dlf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private lpf zzg;
    private lpf zzh;
    private int zzi;

    static {
        dlf dlfVar = new dlf();
        zzb = dlfVar;
        dpf.e(dlf.class, dlfVar);
    }

    public dlf() {
        zqf zqfVar = zqf.d;
        this.zzg = zqfVar;
        this.zzh = zqfVar;
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", tk2.y, "zzf", pi5.y, "zzg", qgf.class, "zzh", qgf.class, "zzi", tk2.r});
        }
        if (i2 == 3) {
            return new dlf();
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
