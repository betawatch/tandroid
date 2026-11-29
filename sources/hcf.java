// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hcf extends umf {
    private static final hcf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        hcf hcfVar = new hcf();
        zzb = hcfVar;
        umf.e(hcf.class, hcfVar);
    }

    public static fcf l() {
        return (fcf) zzb.j();
    }

    public static /* synthetic */ void m(hcf hcfVar, int i) {
        hcfVar.zzd |= 2;
        hcfVar.zzf = i;
    }

    public static /* synthetic */ void n(hcf hcfVar, int i) {
        hcfVar.zzd |= 4;
        hcfVar.zzg = i;
    }

    public static /* synthetic */ void o(hcf hcfVar, boolean z) {
        hcfVar.zzd |= 8;
        hcfVar.zzh = z;
    }

    public static /* synthetic */ void p(hcf hcfVar, int i) {
        hcfVar.zze = i - 1;
        hcfVar.zzd |= 1;
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", yk2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new hcf();
        }
        if (i2 == 4) {
            return new fcf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
