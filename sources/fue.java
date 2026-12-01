// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class fue extends mce {
    private static final fue zzb;

    static {
        fue fueVar = new fue();
        zzb = fueVar;
        mce.k(fue.class, fueVar);
    }

    public static fue n() {
        return zzb;
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new fue();
        }
        if (i2 == 4) {
            return new nzd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
