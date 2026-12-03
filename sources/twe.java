// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class twe extends lde {
    private static final twe zzb;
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
        twe tweVar = new twe();
        zzb = tweVar;
        lde.k(twe.class, tweVar);
    }

    public static /* synthetic */ void n(twe tweVar, int i) {
        tweVar.zzd |= 128;
        tweVar.zzl = i;
    }

    public static /* synthetic */ void o(twe tweVar, int i) {
        tweVar.zzd |= 256;
        tweVar.zzm = i;
    }

    public static /* synthetic */ void p(twe tweVar, int i) {
        tweVar.zzd |= 8;
        tweVar.zzh = i;
    }

    public static /* synthetic */ void q(twe tweVar, long j) {
        tweVar.zzd |= 16;
        tweVar.zzi = j;
    }

    public static /* synthetic */ void r(twe tweVar, long j) {
        tweVar.zzd |= 32;
        tweVar.zzj = j;
    }

    public static /* synthetic */ void s(twe tweVar) {
        tweVar.zzd |= 512;
        tweVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(twe tweVar, String str) {
        str.getClass();
        tweVar.zzd |= 4;
        tweVar.zzg = str;
    }

    public static /* synthetic */ void u(twe tweVar) {
        tweVar.zzd |= 64;
        tweVar.zzk = false;
    }

    public static /* synthetic */ void v(twe tweVar) {
        tweVar.zzd |= 1;
        tweVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(twe tweVar, String str) {
        tweVar.zzd |= 2;
        tweVar.zzf = str;
    }

    public static iwe x() {
        return (iwe) zzb.f();
    }

    @Override // lde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dme(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new twe();
        }
        if (i2 == 4) {
            return new iwe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
