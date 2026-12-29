// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kai extends pki {
    private static final kai zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        kai kaiVar = new kai();
        zzb = kaiVar;
        pki.e(kai.class, kaiVar);
    }

    public static iai l() {
        return (iai) zzb.j();
    }

    public static /* synthetic */ void m(kai kaiVar, int i) {
        kaiVar.zzd |= 2;
        kaiVar.zzf = i;
    }

    public static /* synthetic */ void n(kai kaiVar, int i) {
        kaiVar.zzd |= 4;
        kaiVar.zzg = i;
    }

    public static /* synthetic */ void o(kai kaiVar, int i) {
        kaiVar.zzd |= 8;
        kaiVar.zzh = i;
    }

    public static /* synthetic */ void p(kai kaiVar, int i) {
        kaiVar.zze = i - 1;
        kaiVar.zzd |= 1;
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", ach.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new kai();
        }
        if (i2 == 4) {
            return new iai(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
