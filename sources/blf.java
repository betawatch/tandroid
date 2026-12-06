// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class blf extends xrf {
    private static final blf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        blf blfVar = new blf();
        zzb = blfVar;
        xrf.e(blf.class, blfVar);
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", esf.s, "zzf"});
        }
        if (i2 == 3) {
            return new blf();
        }
        if (i2 == 4) {
            return new xle(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
