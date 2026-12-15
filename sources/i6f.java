// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class i6f extends xhe {
    private static final i6f zzb;
    private int zzd;
    private int zze;

    static {
        i6f i6fVar = new i6f();
        zzb = i6fVar;
        xhe.k(i6f.class, i6fVar);
    }

    public static i6f n() {
        return zzb;
    }

    @Override // xhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pqe(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", t6e.i});
        }
        if (i2 == 3) {
            return new i6f();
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
