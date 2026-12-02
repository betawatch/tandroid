// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
