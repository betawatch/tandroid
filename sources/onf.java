// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class onf extends rrf {
    private static final onf zzb;
    private int zzd;
    private int zze;
    private zrf zzf;
    private zrf zzg;
    private int zzh;

    static {
        onf onfVar = new onf();
        zzb = onfVar;
        rrf.e(onf.class, onfVar);
    }

    public onf() {
        ntf ntfVar = ntf.d;
        this.zzf = ntfVar;
        this.zzg = ntfVar;
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", arf.x, "zzf", ulf.class, "zzg", ulf.class, "zzh"});
        }
        if (i2 == 3) {
            return new onf();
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
