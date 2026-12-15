// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nze extends vhe {
    private static final nze zzb;

    static {
        nze nzeVar = new nze();
        zzb = nzeVar;
        vhe.k(nze.class, nzeVar);
    }

    public static nze n() {
        return zzb;
    }

    @Override // vhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nqe(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new nze();
        }
        if (i2 == 4) {
            return new x4e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
