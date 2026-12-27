// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ueh extends zoh {
    private static final ueh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ueh uehVar = new ueh();
        zzb = uehVar;
        zoh.e(ueh.class, uehVar);
    }

    public static seh l() {
        return (seh) zzb.j();
    }

    public static /* synthetic */ void m(ueh uehVar, int i) {
        uehVar.zzd |= 2;
        uehVar.zzf = i;
    }

    public static /* synthetic */ void n(ueh uehVar, int i) {
        uehVar.zzd |= 4;
        uehVar.zzg = i;
    }

    public static /* synthetic */ void o(ueh uehVar, int i) {
        uehVar.zzd |= 8;
        uehVar.zzh = i;
    }

    public static /* synthetic */ void p(ueh uehVar, int i) {
        uehVar.zze = i - 1;
        uehVar.zzd |= 1;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", jgg.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new ueh();
        }
        if (i2 == 4) {
            return new seh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
