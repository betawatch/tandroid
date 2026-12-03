// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
