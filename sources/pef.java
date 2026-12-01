// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pef extends cpf {
    private static final pef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        pef pefVar = new pef();
        zzb = pefVar;
        cpf.e(pef.class, pefVar);
    }

    public static nef l() {
        return (nef) zzb.j();
    }

    public static /* synthetic */ void m(pef pefVar, int i) {
        pefVar.zzd |= 2;
        pefVar.zzf = i;
    }

    public static /* synthetic */ void n(pef pefVar, int i) {
        pefVar.zzd |= 4;
        pefVar.zzg = i;
    }

    public static /* synthetic */ void o(pef pefVar, boolean z) {
        pefVar.zzd |= 8;
        pefVar.zzh = z;
    }

    public static /* synthetic */ void p(pef pefVar, int i) {
        pefVar.zze = i - 1;
        pefVar.zzd |= 1;
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", tk2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new pef();
        }
        if (i2 == 4) {
            return new nef(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
