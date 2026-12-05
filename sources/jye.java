// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jye extends afe {
    private static final jye zzb;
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
        jye jyeVar = new jye();
        zzb = jyeVar;
        afe.k(jye.class, jyeVar);
    }

    public static /* synthetic */ void n(jye jyeVar, int i) {
        jyeVar.zzd |= 128;
        jyeVar.zzl = i;
    }

    public static /* synthetic */ void o(jye jyeVar, int i) {
        jyeVar.zzd |= 256;
        jyeVar.zzm = i;
    }

    public static /* synthetic */ void p(jye jyeVar, int i) {
        jyeVar.zzd |= 8;
        jyeVar.zzh = i;
    }

    public static /* synthetic */ void q(jye jyeVar, long j) {
        jyeVar.zzd |= 16;
        jyeVar.zzi = j;
    }

    public static /* synthetic */ void r(jye jyeVar, long j) {
        jyeVar.zzd |= 32;
        jyeVar.zzj = j;
    }

    public static /* synthetic */ void s(jye jyeVar) {
        jyeVar.zzd |= 512;
        jyeVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(jye jyeVar, String str) {
        str.getClass();
        jyeVar.zzd |= 4;
        jyeVar.zzg = str;
    }

    public static /* synthetic */ void u(jye jyeVar) {
        jyeVar.zzd |= 64;
        jyeVar.zzk = false;
    }

    public static /* synthetic */ void v(jye jyeVar) {
        jyeVar.zzd |= 1;
        jyeVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(jye jyeVar, String str) {
        jyeVar.zzd |= 2;
        jyeVar.zzf = str;
    }

    public static yxe x() {
        return (yxe) zzb.f();
    }

    @Override // afe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rne(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new jye();
        }
        if (i2 == 4) {
            return new yxe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
