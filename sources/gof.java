// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gof extends rrf {
    private static final gof zzb;
    private int zzd;
    private String zze = "";
    private long zzf;
    private long zzg;
    private hof zzh;

    static {
        gof gofVar = new gof();
        zzb = gofVar;
        rrf.e(gof.class, gofVar);
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new gof();
        }
        if (i2 == 4) {
            return new slf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
