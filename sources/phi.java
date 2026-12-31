// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class phi extends asi {
    private static final phi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        phi phiVar = new phi();
        zzb = phiVar;
        asi.e(phi.class, phiVar);
    }

    public static nhi l() {
        return (nhi) zzb.j();
    }

    public static /* synthetic */ void m(phi phiVar, int i) {
        phiVar.zzd |= 2;
        phiVar.zzf = i;
    }

    public static /* synthetic */ void n(phi phiVar, int i) {
        phiVar.zzd |= 4;
        phiVar.zzg = i;
    }

    public static /* synthetic */ void o(phi phiVar, boolean z) {
        phiVar.zzd |= 8;
        phiVar.zzh = z;
    }

    public static /* synthetic */ void p(phi phiVar, int i) {
        phiVar.zze = i - 1;
        phiVar.zzd |= 1;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", fk7.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new phi();
        }
        if (i2 == 4) {
            return new nhi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
