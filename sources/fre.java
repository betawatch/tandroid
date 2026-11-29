// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fre extends dae {
    private static final fre zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        fre freVar = new fre();
        zzb = freVar;
        dae.k(fre.class, freVar);
    }

    public static /* synthetic */ void n(fre freVar, String str) {
        freVar.zzd |= 8;
        freVar.zzh = str;
    }

    public static /* synthetic */ void o(fre freVar, String str) {
        str.getClass();
        freVar.zzd |= 2;
        freVar.zzf = str;
    }

    public static /* synthetic */ void p(fre freVar, int i) {
        freVar.zzd |= 16;
        freVar.zzi = i;
    }

    public static void q(fre freVar, int i) {
        freVar.zzg = yqb.e(i);
        freVar.zzd |= 4;
    }

    public static /* synthetic */ void r(fre freVar, int i) {
        freVar.zzd |= 1;
        freVar.zze = i;
    }

    public static mqe s() {
        return (mqe) zzb.f();
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", yyd.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new fre();
        }
        if (i2 == 4) {
            return new mqe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
