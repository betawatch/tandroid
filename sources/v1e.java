// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class v1e extends kde {
    private static final v1e zzb;
    private int zzd;
    private String zze = "";

    static {
        v1e v1eVar = new v1e();
        zzb = v1eVar;
        kde.k(v1e.class, v1eVar);
    }

    @Override // kde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cme(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new v1e();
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
