// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cve extends kde {
    private static final cve zzb;

    static {
        cve cveVar = new cve();
        zzb = cveVar;
        kde.k(cve.class, cveVar);
    }

    public static cve n() {
        return zzb;
    }

    @Override // kde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cme(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new cve();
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
