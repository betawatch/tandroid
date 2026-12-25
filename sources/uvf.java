// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uvf extends y5g {
    private static final uvf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        uvf uvfVar = new uvf();
        zzb = uvfVar;
        y5g.e(uvf.class, uvfVar);
    }

    public static svf l() {
        return (svf) zzb.j();
    }

    public static /* synthetic */ void m(uvf uvfVar, int i) {
        uvfVar.zzd |= 2;
        uvfVar.zzf = i;
    }

    public static /* synthetic */ void n(uvf uvfVar, int i) {
        uvfVar.zzd |= 4;
        uvfVar.zzg = i;
    }

    public static /* synthetic */ void o(uvf uvfVar, int i) {
        uvfVar.zzd |= 8;
        uvfVar.zzh = i;
    }

    public static /* synthetic */ void p(uvf uvfVar, int i) {
        uvfVar.zze = i - 1;
        uvfVar.zzd |= 1;
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v7g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", jxe.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new uvf();
        }
        if (i2 == 4) {
            return new svf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
