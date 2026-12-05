// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class twe extends afe {
    private static final twe zzb;

    static {
        twe tweVar = new twe();
        zzb = tweVar;
        afe.k(twe.class, tweVar);
    }

    public static twe n() {
        return zzb;
    }

    @Override // afe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rne(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new twe();
        }
        if (i2 == 4) {
            return new c2e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
