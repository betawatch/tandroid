// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class v0e extends lce {
    private static final v0e zzb;
    private int zzd;
    private String zze = "";

    static {
        v0e v0eVar = new v0e();
        zzb = v0eVar;
        lce.k(v0e.class, v0eVar);
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new v0e();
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
