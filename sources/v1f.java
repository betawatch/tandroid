// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class v1f extends kde {
    private static final v1f zzb;
    private int zzd;
    private int zze;

    static {
        v1f v1fVar = new v1f();
        zzb = v1fVar;
        kde.k(v1f.class, v1fVar);
    }

    public static v1f n() {
        return zzb;
    }

    @Override // kde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cme(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", g2e.i});
        }
        if (i2 == 3) {
            return new v1f();
        }
        if (i2 == 4) {
            return new m0e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
