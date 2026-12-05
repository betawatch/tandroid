// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nmf extends rrf {
    private static final nmf zzb;
    private int zzd;
    private zrf zze;
    private zrf zzf;
    private cnf zzg;

    static {
        nmf nmfVar = new nmf();
        zzb = nmfVar;
        rrf.e(nmf.class, nmfVar);
    }

    public nmf() {
        ntf ntfVar = ntf.d;
        this.zze = ntfVar;
        this.zzf = ntfVar;
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", lnf.class, "zzf", zif.class, "zzg"});
        }
        if (i2 == 3) {
            return new nmf();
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
