// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eue extends lce {
    private static final eue zzb;

    static {
        eue eueVar = new eue();
        zzb = eueVar;
        lce.k(eue.class, eueVar);
    }

    public static eue n() {
        return zzb;
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new eue();
        }
        if (i2 == 4) {
            return new mzd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
