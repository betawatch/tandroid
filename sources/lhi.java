// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lhi extends asi {
    private static final lhi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        lhi lhiVar = new lhi();
        zzb = lhiVar;
        asi.e(lhi.class, lhiVar);
    }

    public static jhi l() {
        return (jhi) zzb.j();
    }

    public static /* synthetic */ void m(lhi lhiVar, int i) {
        lhiVar.zzd |= 2;
        lhiVar.zzf = i;
    }

    public static /* synthetic */ void n(lhi lhiVar, int i) {
        lhiVar.zzd |= 4;
        lhiVar.zzg = i;
    }

    public static /* synthetic */ void o(lhi lhiVar, int i) {
        lhiVar.zzd |= 8;
        lhiVar.zzh = i;
    }

    public static /* synthetic */ void p(lhi lhiVar, int i) {
        lhiVar.zzd |= 16;
        lhiVar.zzi = i;
    }

    public static /* synthetic */ void q(lhi lhiVar, int i) {
        lhiVar.zze = i - 1;
        lhiVar.zzd |= 1;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", bj5.x, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new lhi();
        }
        if (i2 == 4) {
            return new jhi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
