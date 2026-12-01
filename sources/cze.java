// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cze extends lce {
    private static final cze zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private uve zzg;
    private gwe zzh;

    static {
        cze czeVar = new cze();
        zzb = czeVar;
        lce.k(cze.class, czeVar);
    }

    public static /* synthetic */ void n(cze czeVar, nre nreVar) {
        czeVar.zzf = nreVar;
        czeVar.zze = 2;
    }

    public static /* synthetic */ void o(cze czeVar, nse nseVar) {
        czeVar.zzf = nseVar;
        czeVar.zze = 3;
    }

    public static /* synthetic */ void p(cze czeVar, eue eueVar) {
        eueVar.getClass();
        czeVar.zzf = eueVar;
        czeVar.zze = 7;
    }

    public static /* synthetic */ void q(cze czeVar, uve uveVar) {
        uveVar.getClass();
        czeVar.zzg = uveVar;
        czeVar.zzd |= 1;
    }

    public static /* synthetic */ void r(cze czeVar, i0f i0fVar) {
        czeVar.zzf = i0fVar;
        czeVar.zze = 8;
    }

    public static /* synthetic */ void s(cze czeVar, x0f x0fVar) {
        czeVar.zzf = x0fVar;
        czeVar.zze = 4;
    }

    public static uye t() {
        return (uye) zzb.f();
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", nre.class, nse.class, x0f.class, eve.class, "zzh", eue.class, i0f.class});
        }
        if (i2 == 3) {
            return new cze();
        }
        if (i2 == 4) {
            return new uye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
