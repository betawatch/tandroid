// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class khf extends xrf {
    private static final khf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        khf khfVar = new khf();
        zzb = khfVar;
        xrf.e(khf.class, khfVar);
    }

    public static ihf l() {
        return (ihf) zzb.j();
    }

    public static /* synthetic */ void m(khf khfVar, int i) {
        khfVar.zzd |= 2;
        khfVar.zzf = i;
    }

    public static /* synthetic */ void n(khf khfVar, int i) {
        khfVar.zzd |= 4;
        khfVar.zzg = i;
    }

    public static /* synthetic */ void o(khf khfVar, boolean z) {
        khfVar.zzd |= 8;
        khfVar.zzh = z;
    }

    public static /* synthetic */ void p(khf khfVar, int i) {
        khfVar.zze = i - 1;
        khfVar.zzd |= 1;
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", ll2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new khf();
        }
        if (i2 == 4) {
            return new ihf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
