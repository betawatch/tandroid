// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cte extends jbe {
    private static final cte zzb;

    static {
        cte cteVar = new cte();
        zzb = cteVar;
        jbe.k(cte.class, cteVar);
    }

    public static cte n() {
        return zzb;
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new cte();
        }
        if (i2 == 4) {
            return new kyd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
