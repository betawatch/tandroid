// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class r9f extends gle {
    private static final r9f zzb;
    private int zzd;
    private int zze;

    static {
        r9f r9fVar = new r9f();
        zzb = r9fVar;
        gle.k(r9f.class, r9fVar);
    }

    public static r9f n() {
        return zzb;
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", bae.i});
        }
        if (i2 == 3) {
            return new r9f();
        }
        if (i2 == 4) {
            return new h8e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
