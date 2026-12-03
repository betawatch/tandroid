// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ahf extends cqf {
    private static final ahf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ahf ahfVar = new ahf();
        zzb = ahfVar;
        cqf.e(ahf.class, ahfVar);
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", qdf.r, "zzf", khe.h});
        }
        if (i2 == 3) {
            return new ahf();
        }
        if (i2 == 4) {
            return new cke(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
