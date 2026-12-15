// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bze extends jhe {
    private static final bze zzb;

    static {
        bze bzeVar = new bze();
        zzb = bzeVar;
        jhe.k(bze.class, bzeVar);
    }

    public static bze n() {
        return zzb;
    }

    @Override // jhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bqe(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new bze();
        }
        if (i2 == 4) {
            return new l4e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
