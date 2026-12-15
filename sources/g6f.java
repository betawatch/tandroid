// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class g6f extends vhe {
    private static final g6f zzb;
    private int zzd;
    private int zze;

    static {
        g6f g6fVar = new g6f();
        zzb = g6fVar;
        vhe.k(g6f.class, g6fVar);
    }

    public static g6f n() {
        return zzb;
    }

    @Override // vhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nqe(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", r6e.i});
        }
        if (i2 == 3) {
            return new g6f();
        }
        if (i2 == 4) {
            return new x4e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
