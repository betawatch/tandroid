// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hwe extends p9e {
    private static final hwe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private zse zzg;
    private lte zzh;

    static {
        hwe hweVar = new hwe();
        zzb = hweVar;
        p9e.k(hwe.class, hweVar);
    }

    public static /* synthetic */ void n(hwe hweVar, toe toeVar) {
        hweVar.zzf = toeVar;
        hweVar.zze = 2;
    }

    public static /* synthetic */ void o(hwe hweVar, tpe tpeVar) {
        hweVar.zzf = tpeVar;
        hweVar.zze = 3;
    }

    public static /* synthetic */ void p(hwe hweVar, jre jreVar) {
        jreVar.getClass();
        hweVar.zzf = jreVar;
        hweVar.zze = 7;
    }

    public static /* synthetic */ void q(hwe hweVar, zse zseVar) {
        zseVar.getClass();
        hweVar.zzg = zseVar;
        hweVar.zzd |= 1;
    }

    public static /* synthetic */ void r(hwe hweVar, nxe nxeVar) {
        hweVar.zzf = nxeVar;
        hweVar.zze = 8;
    }

    public static /* synthetic */ void s(hwe hweVar, cye cyeVar) {
        hweVar.zzf = cyeVar;
        hweVar.zze = 4;
    }

    public static yve t() {
        return (yve) zzb.f();
    }

    @Override // p9e
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iie(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", toe.class, tpe.class, cye.class, jse.class, "zzh", jre.class, nxe.class});
        }
        if (i2 == 3) {
            return new hwe();
        }
        if (i2 == 4) {
            return new yve(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
