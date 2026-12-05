// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ggf extends rrf {
    private static final ggf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        ggf ggfVar = new ggf();
        zzb = ggfVar;
        rrf.e(ggf.class, ggfVar);
    }

    public static dgf l() {
        return (dgf) zzb.j();
    }

    public static /* synthetic */ void m(ggf ggfVar, String str) {
        str.getClass();
        ggfVar.zzd |= 1;
        ggfVar.zze = str;
    }

    public static /* synthetic */ void n(ggf ggfVar, String str) {
        str.getClass();
        ggfVar.zzd |= 2;
        ggfVar.zzf = str;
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
            return new ggf();
        }
        if (i2 == 4) {
            return new dgf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
