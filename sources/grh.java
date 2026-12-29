// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class grh extends a8h {
    private static final grh zzb;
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
        grh grhVar = new grh();
        zzb = grhVar;
        a8h.k(grh.class, grhVar);
    }

    public static /* synthetic */ void n(grh grhVar, int i) {
        grhVar.zzd |= 128;
        grhVar.zzl = i;
    }

    public static /* synthetic */ void o(grh grhVar, int i) {
        grhVar.zzd |= 256;
        grhVar.zzm = i;
    }

    public static /* synthetic */ void p(grh grhVar, int i) {
        grhVar.zzd |= 8;
        grhVar.zzh = i;
    }

    public static /* synthetic */ void q(grh grhVar, long j) {
        grhVar.zzd |= 16;
        grhVar.zzi = j;
    }

    public static /* synthetic */ void r(grh grhVar, long j) {
        grhVar.zzd |= 32;
        grhVar.zzj = j;
    }

    public static /* synthetic */ void s(grh grhVar) {
        grhVar.zzd |= 512;
        grhVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(grh grhVar, String str) {
        str.getClass();
        grhVar.zzd |= 4;
        grhVar.zzg = str;
    }

    public static /* synthetic */ void u(grh grhVar) {
        grhVar.zzd |= 64;
        grhVar.zzk = false;
    }

    public static /* synthetic */ void v(grh grhVar) {
        grhVar.zzd |= 1;
        grhVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(grh grhVar, String str) {
        grhVar.zzd |= 2;
        grhVar.zzf = str;
    }

    public static vqh x() {
        return (vqh) zzb.f();
    }

    @Override // a8h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qgh(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new grh();
        }
        if (i2 == 4) {
            return new vqh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
