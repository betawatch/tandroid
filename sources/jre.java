// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jre extends p9e {
    private static final jre zzb;

    static {
        jre jreVar = new jre();
        zzb = jreVar;
        p9e.k(jre.class, jreVar);
    }

    public static jre n() {
        return zzb;
    }

    @Override // p9e
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iie(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new jre();
        }
        if (i2 == 4) {
            return new rwd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
