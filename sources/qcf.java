// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qcf extends jte {
    private static final qcf zzb;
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
        qcf qcfVar = new qcf();
        zzb = qcfVar;
        jte.k(qcf.class, qcfVar);
    }

    public static /* synthetic */ void n(qcf qcfVar, int i) {
        qcfVar.zzd |= 128;
        qcfVar.zzl = i;
    }

    public static /* synthetic */ void o(qcf qcfVar, int i) {
        qcfVar.zzd |= 256;
        qcfVar.zzm = i;
    }

    public static /* synthetic */ void p(qcf qcfVar, int i) {
        qcfVar.zzd |= 8;
        qcfVar.zzh = i;
    }

    public static /* synthetic */ void q(qcf qcfVar, long j) {
        qcfVar.zzd |= 16;
        qcfVar.zzi = j;
    }

    public static /* synthetic */ void r(qcf qcfVar, long j) {
        qcfVar.zzd |= 32;
        qcfVar.zzj = j;
    }

    public static /* synthetic */ void s(qcf qcfVar) {
        qcfVar.zzd |= 512;
        qcfVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(qcf qcfVar, String str) {
        str.getClass();
        qcfVar.zzd |= 4;
        qcfVar.zzg = str;
    }

    public static /* synthetic */ void u(qcf qcfVar) {
        qcfVar.zzd |= 64;
        qcfVar.zzk = false;
    }

    public static /* synthetic */ void v(qcf qcfVar) {
        qcfVar.zzd |= 1;
        qcfVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(qcf qcfVar, String str) {
        qcfVar.zzd |= 2;
        qcfVar.zzf = str;
    }

    public static fcf x() {
        return (fcf) zzb.f();
    }

    @Override // jte
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a2f(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new qcf();
        }
        if (i2 == 4) {
            return new fcf(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
