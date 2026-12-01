// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nte extends lce {
    private static final nte zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        nte nteVar = new nte();
        zzb = nteVar;
        lce.k(nte.class, nteVar);
    }

    public static /* synthetic */ void n(nte nteVar, String str) {
        nteVar.zzd |= 8;
        nteVar.zzh = str;
    }

    public static /* synthetic */ void o(nte nteVar, String str) {
        str.getClass();
        nteVar.zzd |= 2;
        nteVar.zzf = str;
    }

    public static /* synthetic */ void p(nte nteVar, int i) {
        nteVar.zzd |= 16;
        nteVar.zzi = i;
    }

    public static void q(nte nteVar, int i) {
        nteVar.zzg = nsb.e(i);
        nteVar.zzd |= 4;
    }

    public static /* synthetic */ void r(nte nteVar, int i) {
        nteVar.zzd |= 1;
        nteVar.zze = i;
    }

    public static use s() {
        return (use) zzb.f();
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", g1e.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new nte();
        }
        if (i2 == 4) {
            return new use(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
