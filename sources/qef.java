// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class qef extends dpf {
    private static final qef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        qef qefVar = new qef();
        zzb = qefVar;
        dpf.e(qef.class, qefVar);
    }

    public static oef l() {
        return (oef) zzb.j();
    }

    public static /* synthetic */ void m(qef qefVar, int i) {
        qefVar.zzd |= 2;
        qefVar.zzf = i;
    }

    public static /* synthetic */ void n(qef qefVar, int i) {
        qefVar.zzd |= 4;
        qefVar.zzg = i;
    }

    public static /* synthetic */ void o(qef qefVar, boolean z) {
        qefVar.zzd |= 8;
        qefVar.zzh = z;
    }

    public static /* synthetic */ void p(qef qefVar, int i) {
        qefVar.zze = i - 1;
        qefVar.zzd |= 1;
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", tk2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new qef();
        }
        if (i2 == 4) {
            return new oef(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
