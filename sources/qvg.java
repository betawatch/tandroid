// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qvg extends jcg {
    private static final qvg zzb;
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
        qvg qvgVar = new qvg();
        zzb = qvgVar;
        jcg.k(qvg.class, qvgVar);
    }

    public static /* synthetic */ void n(qvg qvgVar, int i) {
        qvgVar.zzd |= 128;
        qvgVar.zzl = i;
    }

    public static /* synthetic */ void o(qvg qvgVar, int i) {
        qvgVar.zzd |= 256;
        qvgVar.zzm = i;
    }

    public static /* synthetic */ void p(qvg qvgVar, int i) {
        qvgVar.zzd |= 8;
        qvgVar.zzh = i;
    }

    public static /* synthetic */ void q(qvg qvgVar, long j) {
        qvgVar.zzd |= 16;
        qvgVar.zzi = j;
    }

    public static /* synthetic */ void r(qvg qvgVar, long j) {
        qvgVar.zzd |= 32;
        qvgVar.zzj = j;
    }

    public static /* synthetic */ void s(qvg qvgVar) {
        qvgVar.zzd |= 512;
        qvgVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(qvg qvgVar, String str) {
        str.getClass();
        qvgVar.zzd |= 4;
        qvgVar.zzg = str;
    }

    public static /* synthetic */ void u(qvg qvgVar) {
        qvgVar.zzd |= 64;
        qvgVar.zzk = false;
    }

    public static /* synthetic */ void v(qvg qvgVar) {
        qvgVar.zzd |= 1;
        qvgVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(qvg qvgVar, String str) {
        qvgVar.zzd |= 2;
        qvgVar.zzf = str;
    }

    public static fvg x() {
        return (fvg) zzb.f();
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new qvg();
        }
        if (i2 == 4) {
            return new fvg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
