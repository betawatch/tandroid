// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ahf extends rrf {
    private static final ahf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ahf ahfVar = new ahf();
        zzb = ahfVar;
        rrf.e(ahf.class, ahfVar);
    }

    public static zgf l() {
        return (zgf) zzb.j();
    }

    public static /* synthetic */ void m(ahf ahfVar, int i) {
        ahfVar.zzd |= 2;
        ahfVar.zzf = i;
    }

    public static /* synthetic */ void n(ahf ahfVar, int i) {
        ahfVar.zzd |= 4;
        ahfVar.zzg = i;
    }

    public static /* synthetic */ void o(ahf ahfVar, int i) {
        ahfVar.zzd |= 8;
        ahfVar.zzh = i;
    }

    public static /* synthetic */ void p(ahf ahfVar, int i) {
        ahfVar.zzd |= 16;
        ahfVar.zzi = i;
    }

    public static /* synthetic */ void q(ahf ahfVar, int i) {
        ahfVar.zze = i - 1;
        ahfVar.zzd |= 1;
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", yrf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ahf();
        }
        if (i2 == 4) {
            return new zgf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
