// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ehf extends rrf {
    private static final ehf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ehf ehfVar = new ehf();
        zzb = ehfVar;
        rrf.e(ehf.class, ehfVar);
    }

    public static chf l() {
        return (chf) zzb.j();
    }

    public static /* synthetic */ void m(ehf ehfVar, int i) {
        ehfVar.zzd |= 2;
        ehfVar.zzf = i;
    }

    public static /* synthetic */ void n(ehf ehfVar, int i) {
        ehfVar.zzd |= 4;
        ehfVar.zzg = i;
    }

    public static /* synthetic */ void o(ehf ehfVar, boolean z) {
        ehfVar.zzd |= 8;
        ehfVar.zzh = z;
    }

    public static /* synthetic */ void p(ehf ehfVar, int i) {
        ehfVar.zze = i - 1;
        ehfVar.zzd |= 1;
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", gl2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new ehf();
        }
        if (i2 == 4) {
            return new chf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
