// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class f1f extends xhe {
    private static final f1f zzb;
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
        f1f f1fVar = new f1f();
        zzb = f1fVar;
        xhe.k(f1f.class, f1fVar);
    }

    public static /* synthetic */ void n(f1f f1fVar, int i) {
        f1fVar.zzd |= 128;
        f1fVar.zzl = i;
    }

    public static /* synthetic */ void o(f1f f1fVar, int i) {
        f1fVar.zzd |= 256;
        f1fVar.zzm = i;
    }

    public static /* synthetic */ void p(f1f f1fVar, int i) {
        f1fVar.zzd |= 8;
        f1fVar.zzh = i;
    }

    public static /* synthetic */ void q(f1f f1fVar, long j) {
        f1fVar.zzd |= 16;
        f1fVar.zzi = j;
    }

    public static /* synthetic */ void r(f1f f1fVar, long j) {
        f1fVar.zzd |= 32;
        f1fVar.zzj = j;
    }

    public static /* synthetic */ void s(f1f f1fVar) {
        f1fVar.zzd |= 512;
        f1fVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(f1f f1fVar, String str) {
        str.getClass();
        f1fVar.zzd |= 4;
        f1fVar.zzg = str;
    }

    public static /* synthetic */ void u(f1f f1fVar) {
        f1fVar.zzd |= 64;
        f1fVar.zzk = false;
    }

    public static /* synthetic */ void v(f1f f1fVar) {
        f1fVar.zzd |= 1;
        f1fVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(f1f f1fVar, String str) {
        f1fVar.zzd |= 2;
        f1fVar.zzf = str;
    }

    public static u0f x() {
        return (u0f) zzb.f();
    }

    @Override // xhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pqe(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new f1f();
        }
        if (i2 == 4) {
            return new u0f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
