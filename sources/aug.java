// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class aug extends jcg {
    private static final aug zzb;

    static {
        aug augVar = new aug();
        zzb = augVar;
        jcg.k(aug.class, augVar);
    }

    public static aug n() {
        return zzb;
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new aug();
        }
        if (i2 == 4) {
            return new lzf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
