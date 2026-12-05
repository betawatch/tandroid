// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class skf extends rrf {
    private static final skf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private bkf zzg;

    static {
        skf skfVar = new skf();
        zzb = skfVar;
        rrf.e(skf.class, skfVar);
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new skf();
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
