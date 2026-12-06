// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fnf extends xrf {
    private static final fnf zzb;
    private int zzd;
    private String zze = "";
    private fsf zzf;
    private fsf zzg;
    private boolean zzh;

    static {
        fnf fnfVar = new fnf();
        zzb = fnfVar;
        xrf.e(fnf.class, fnfVar);
    }

    public fnf() {
        ttf ttfVar = ttf.d;
        this.zzf = ttfVar;
        this.zzg = ttfVar;
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", hkf.class, "zzg", kjf.class, "zzh"});
        }
        if (i2 == 3) {
            return new fnf();
        }
        if (i2 == 4) {
            return new ylf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
