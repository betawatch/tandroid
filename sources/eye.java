// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eye extends lce {
    private static final eye zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        eye eyeVar = new eye();
        zzb = eyeVar;
        lce.k(eye.class, eyeVar);
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", g1e.h, "zzf"});
        }
        if (i2 == 3) {
            return new eye();
        }
        if (i2 == 4) {
            return new mzd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
