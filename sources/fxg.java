// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fxg extends ydg {
    private static final fxg zzb;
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
        fxg fxgVar = new fxg();
        zzb = fxgVar;
        ydg.k(fxg.class, fxgVar);
    }

    public static /* synthetic */ void n(fxg fxgVar, int i) {
        fxgVar.zzd |= 128;
        fxgVar.zzl = i;
    }

    public static /* synthetic */ void o(fxg fxgVar, int i) {
        fxgVar.zzd |= 256;
        fxgVar.zzm = i;
    }

    public static /* synthetic */ void p(fxg fxgVar, int i) {
        fxgVar.zzd |= 8;
        fxgVar.zzh = i;
    }

    public static /* synthetic */ void q(fxg fxgVar, long j) {
        fxgVar.zzd |= 16;
        fxgVar.zzi = j;
    }

    public static /* synthetic */ void r(fxg fxgVar, long j) {
        fxgVar.zzd |= 32;
        fxgVar.zzj = j;
    }

    public static /* synthetic */ void s(fxg fxgVar) {
        fxgVar.zzd |= 512;
        fxgVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(fxg fxgVar, String str) {
        str.getClass();
        fxgVar.zzd |= 4;
        fxgVar.zzg = str;
    }

    public static /* synthetic */ void u(fxg fxgVar) {
        fxgVar.zzd |= 64;
        fxgVar.zzk = false;
    }

    public static /* synthetic */ void v(fxg fxgVar) {
        fxgVar.zzd |= 1;
        fxgVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(fxg fxgVar, String str) {
        fxgVar.zzd |= 2;
        fxgVar.zzf = str;
    }

    public static uwg x() {
        return (uwg) zzb.f();
    }

    @Override // ydg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pmg(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new fxg();
        }
        if (i2 == 4) {
            return new uwg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
