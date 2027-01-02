// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rhi extends tri {
    private static final rhi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        rhi rhiVar = new rhi();
        zzb = rhiVar;
        tri.e(rhi.class, rhiVar);
    }

    public static phi l() {
        return (phi) zzb.j();
    }

    public static /* synthetic */ void m(rhi rhiVar, int i) {
        rhiVar.zzd |= 2;
        rhiVar.zzf = i;
    }

    public static /* synthetic */ void n(rhi rhiVar, int i) {
        rhiVar.zzd |= 4;
        rhiVar.zzg = i;
    }

    public static /* synthetic */ void o(rhi rhiVar, int i) {
        rhiVar.zzd |= 8;
        rhiVar.zzh = i;
    }

    public static /* synthetic */ void p(rhi rhiVar, int i) {
        rhiVar.zze = i - 1;
        rhiVar.zzd |= 1;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", hjh.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new rhi();
        }
        if (i2 == 4) {
            return new phi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
