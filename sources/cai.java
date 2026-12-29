// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cai extends pki {
    private static final cai zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        cai caiVar = new cai();
        zzb = caiVar;
        pki.e(cai.class, caiVar);
    }

    public static aai l() {
        return (aai) zzb.j();
    }

    public static /* synthetic */ void m(cai caiVar, int i) {
        caiVar.zzd |= 2;
        caiVar.zzf = i;
    }

    public static /* synthetic */ void n(cai caiVar, int i) {
        caiVar.zzd |= 4;
        caiVar.zzg = i;
    }

    public static /* synthetic */ void o(cai caiVar, boolean z) {
        caiVar.zzd |= 8;
        caiVar.zzh = z;
    }

    public static /* synthetic */ void p(cai caiVar, int i) {
        caiVar.zze = i - 1;
        caiVar.zzd |= 1;
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", lo7.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new cai();
        }
        if (i2 == 4) {
            return new aai(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
