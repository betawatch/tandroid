// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mhf extends rrf {
    private static final mhf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        mhf mhfVar = new mhf();
        zzb = mhfVar;
        rrf.e(mhf.class, mhfVar);
    }

    public static khf l() {
        return (khf) zzb.j();
    }

    public static /* synthetic */ void m(mhf mhfVar, int i) {
        mhfVar.zzd |= 2;
        mhfVar.zzf = i;
    }

    public static /* synthetic */ void n(mhf mhfVar, int i) {
        mhfVar.zzd |= 4;
        mhfVar.zzg = i;
    }

    public static /* synthetic */ void o(mhf mhfVar, int i) {
        mhfVar.zzd |= 8;
        mhfVar.zzh = i;
    }

    public static /* synthetic */ void p(mhf mhfVar, int i) {
        mhfVar.zze = i - 1;
        mhfVar.zzd |= 1;
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", tj5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new mhf();
        }
        if (i2 == 4) {
            return new khf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
