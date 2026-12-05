// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rhf extends rrf {
    private static final rhf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        rhf rhfVar = new rhf();
        zzb = rhfVar;
        rrf.e(rhf.class, rhfVar);
    }

    public static phf l() {
        return (phf) zzb.j();
    }

    public static /* synthetic */ void m(rhf rhfVar, int i) {
        rhfVar.zzd |= 2;
        rhfVar.zzf = i;
    }

    public static /* synthetic */ void n(rhf rhfVar, int i) {
        rhfVar.zze = i - 1;
        rhfVar.zzd |= 1;
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", lif.y, "zzf"});
        }
        if (i2 == 3) {
            return new rhf();
        }
        if (i2 == 4) {
            return new phf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
