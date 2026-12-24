// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class otf extends xxf {
    private static final otf zzb;
    private int zzd;
    private String zze = "";

    static {
        otf otfVar = new otf();
        zzb = otfVar;
        xxf.e(otf.class, otfVar);
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new otf();
        }
        if (i2 == 4) {
            return new yrf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
