// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class blf extends rrf {
    private static final blf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        blf blfVar = new blf();
        zzb = blfVar;
        rrf.e(blf.class, blfVar);
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new blf();
        }
        if (i2 == 4) {
            return new rle(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
