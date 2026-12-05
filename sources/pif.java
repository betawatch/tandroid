// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pif extends rrf {
    private static final pif zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        pif pifVar = new pif();
        zzb = pifVar;
        rrf.e(pif.class, pifVar);
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", fff.r, "zzf", aje.h});
        }
        if (i2 == 3) {
            return new pif();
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
