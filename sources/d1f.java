// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class d1f extends vhe {
    private static final d1f zzb;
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
        d1f d1fVar = new d1f();
        zzb = d1fVar;
        vhe.k(d1f.class, d1fVar);
    }

    public static /* synthetic */ void n(d1f d1fVar, int i) {
        d1fVar.zzd |= 128;
        d1fVar.zzl = i;
    }

    public static /* synthetic */ void o(d1f d1fVar, int i) {
        d1fVar.zzd |= 256;
        d1fVar.zzm = i;
    }

    public static /* synthetic */ void p(d1f d1fVar, int i) {
        d1fVar.zzd |= 8;
        d1fVar.zzh = i;
    }

    public static /* synthetic */ void q(d1f d1fVar, long j) {
        d1fVar.zzd |= 16;
        d1fVar.zzi = j;
    }

    public static /* synthetic */ void r(d1f d1fVar, long j) {
        d1fVar.zzd |= 32;
        d1fVar.zzj = j;
    }

    public static /* synthetic */ void s(d1f d1fVar) {
        d1fVar.zzd |= 512;
        d1fVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(d1f d1fVar, String str) {
        str.getClass();
        d1fVar.zzd |= 4;
        d1fVar.zzg = str;
    }

    public static /* synthetic */ void u(d1f d1fVar) {
        d1fVar.zzd |= 64;
        d1fVar.zzk = false;
    }

    public static /* synthetic */ void v(d1f d1fVar) {
        d1fVar.zzd |= 1;
        d1fVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(d1f d1fVar, String str) {
        d1fVar.zzd |= 2;
        d1fVar.zzf = str;
    }

    public static s0f x() {
        return (s0f) zzb.f();
    }

    @Override // vhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nqe(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new d1f();
        }
        if (i2 == 4) {
            return new s0f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
