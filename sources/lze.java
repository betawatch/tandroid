// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lze extends the {
    private static final lze zzb;

    static {
        lze lzeVar = new lze();
        zzb = lzeVar;
        the.k(lze.class, lzeVar);
    }

    public static lze n() {
        return zzb;
    }

    @Override // the
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lqe(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new lze();
        }
        if (i2 == 4) {
            return new v4e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
