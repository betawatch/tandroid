// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ote extends mce {
    private static final ote zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        ote oteVar = new ote();
        zzb = oteVar;
        mce.k(ote.class, oteVar);
    }

    public static /* synthetic */ void n(ote oteVar, String str) {
        oteVar.zzd |= 8;
        oteVar.zzh = str;
    }

    public static /* synthetic */ void o(ote oteVar, String str) {
        str.getClass();
        oteVar.zzd |= 2;
        oteVar.zzf = str;
    }

    public static /* synthetic */ void p(ote oteVar, int i) {
        oteVar.zzd |= 16;
        oteVar.zzi = i;
    }

    public static void q(ote oteVar, int i) {
        oteVar.zzg = psb.e(i);
        oteVar.zzd |= 4;
    }

    public static /* synthetic */ void r(ote oteVar, int i) {
        oteVar.zzd |= 1;
        oteVar.zze = i;
    }

    public static vse s() {
        return (vse) zzb.f();
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", h1e.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ote();
        }
        if (i2 == 4) {
            return new vse(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
