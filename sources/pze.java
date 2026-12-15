// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pze extends xhe {
    private static final pze zzb;

    static {
        pze pzeVar = new pze();
        zzb = pzeVar;
        xhe.k(pze.class, pzeVar);
    }

    public static pze n() {
        return zzb;
    }

    @Override // xhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pqe(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new pze();
        }
        if (i2 == 4) {
            return new z4e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
