// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nyh extends hfh {
    private static final nyh zzb;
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
        nyh nyhVar = new nyh();
        zzb = nyhVar;
        hfh.k(nyh.class, nyhVar);
    }

    public static /* synthetic */ void n(nyh nyhVar, int i) {
        nyhVar.zzd |= 128;
        nyhVar.zzl = i;
    }

    public static /* synthetic */ void o(nyh nyhVar, int i) {
        nyhVar.zzd |= 256;
        nyhVar.zzm = i;
    }

    public static /* synthetic */ void p(nyh nyhVar, int i) {
        nyhVar.zzd |= 8;
        nyhVar.zzh = i;
    }

    public static /* synthetic */ void q(nyh nyhVar, long j) {
        nyhVar.zzd |= 16;
        nyhVar.zzi = j;
    }

    public static /* synthetic */ void r(nyh nyhVar, long j) {
        nyhVar.zzd |= 32;
        nyhVar.zzj = j;
    }

    public static /* synthetic */ void s(nyh nyhVar) {
        nyhVar.zzd |= 512;
        nyhVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(nyh nyhVar, String str) {
        str.getClass();
        nyhVar.zzd |= 4;
        nyhVar.zzg = str;
    }

    public static /* synthetic */ void u(nyh nyhVar) {
        nyhVar.zzd |= 64;
        nyhVar.zzk = false;
    }

    public static /* synthetic */ void v(nyh nyhVar) {
        nyhVar.zzd |= 1;
        nyhVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(nyh nyhVar, String str) {
        nyhVar.zzd |= 2;
        nyhVar.zzf = str;
    }

    public static cyh x() {
        return (cyh) zzb.f();
    }

    @Override // hfh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xnh(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new nyh();
        }
        if (i2 == 4) {
            return new cyh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
