// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pcf extends umf {
    private static final pcf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        pcf pcfVar = new pcf();
        zzb = pcfVar;
        umf.e(pcf.class, pcfVar);
    }

    public static ncf l() {
        return (ncf) zzb.j();
    }

    public static /* synthetic */ void m(pcf pcfVar, int i) {
        pcfVar.zzd |= 2;
        pcfVar.zzf = i;
    }

    public static /* synthetic */ void n(pcf pcfVar, int i) {
        pcfVar.zzd |= 4;
        pcfVar.zzg = i;
    }

    public static /* synthetic */ void o(pcf pcfVar, int i) {
        pcfVar.zzd |= 8;
        pcfVar.zzh = i;
    }

    public static /* synthetic */ void p(pcf pcfVar, int i) {
        pcfVar.zze = i - 1;
        pcfVar.zzd |= 1;
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", jh5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new pcf();
        }
        if (i2 == 4) {
            return new ncf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
