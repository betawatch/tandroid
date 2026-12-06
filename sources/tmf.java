// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tmf extends xrf {
    private static final tmf zzb;
    private int zzd;
    private fsf zze;
    private fsf zzf;
    private inf zzg;

    static {
        tmf tmfVar = new tmf();
        zzb = tmfVar;
        xrf.e(tmf.class, tmfVar);
    }

    public tmf() {
        ttf ttfVar = ttf.d;
        this.zze = ttfVar;
        this.zzf = ttfVar;
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", rnf.class, "zzf", fjf.class, "zzg"});
        }
        if (i2 == 3) {
            return new tmf();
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
