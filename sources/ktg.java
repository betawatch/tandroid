// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ktg extends jcg {
    private static final ktg zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        ktg ktgVar = new ktg();
        zzb = ktgVar;
        jcg.k(ktg.class, ktgVar);
    }

    public static /* synthetic */ void n(ktg ktgVar, String str) {
        ktgVar.zzd |= 8;
        ktgVar.zzh = str;
    }

    public static /* synthetic */ void o(ktg ktgVar, String str) {
        str.getClass();
        ktgVar.zzd |= 2;
        ktgVar.zzf = str;
    }

    public static /* synthetic */ void p(ktg ktgVar, int i) {
        ktgVar.zzd |= 16;
        ktgVar.zzi = i;
    }

    public static void q(ktg ktgVar, int i) {
        ktgVar.zzg = vsf.c(i);
        ktgVar.zzd |= 4;
    }

    public static /* synthetic */ void r(ktg ktgVar, int i) {
        ktgVar.zzd |= 1;
        ktgVar.zze = i;
    }

    public static rsg s() {
        return (rsg) zzb.f();
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", f1g.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ktg();
        }
        if (i2 == 4) {
            return new rsg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
