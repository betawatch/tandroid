// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gwe extends lce {
    private static final gwe zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        gwe gweVar = new gwe();
        zzb = gweVar;
        lce.k(gwe.class, gweVar);
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new gwe();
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
