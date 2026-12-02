// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
