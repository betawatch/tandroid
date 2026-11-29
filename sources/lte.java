// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lte extends dae {
    private static final lte zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        lte lteVar = new lte();
        zzb = lteVar;
        dae.k(lte.class, lteVar);
    }

    public static /* synthetic */ void n(lte lteVar, int i) {
        lteVar.zzd |= 128;
        lteVar.zzl = i;
    }

    public static /* synthetic */ void o(lte lteVar, int i) {
        lteVar.zzd |= 256;
        lteVar.zzm = i;
    }

    public static /* synthetic */ void p(lte lteVar, int i) {
        lteVar.zzd |= 8;
        lteVar.zzh = i;
    }

    public static /* synthetic */ void q(lte lteVar, long j) {
        lteVar.zzd |= 16;
        lteVar.zzi = j;
    }

    public static /* synthetic */ void r(lte lteVar, long j) {
        lteVar.zzd |= 32;
        lteVar.zzj = j;
    }

    public static /* synthetic */ void s(lte lteVar) {
        lteVar.zzd |= 512;
        lteVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(lte lteVar, String str) {
        str.getClass();
        lteVar.zzd |= 4;
        lteVar.zzg = str;
    }

    public static /* synthetic */ void u(lte lteVar) {
        lteVar.zzd |= 64;
        lteVar.zzk = false;
    }

    public static /* synthetic */ void v(lte lteVar) {
        lteVar.zzd |= 1;
        lteVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(lte lteVar, String str) {
        lteVar.zzd |= 2;
        lteVar.zzf = str;
    }

    public static ate x() {
        return (ate) zzb.f();
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new lte();
        }
        if (i2 == 4) {
            return new ate(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
