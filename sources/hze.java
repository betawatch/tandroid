// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hze extends yfe {
    private static final hze zzb;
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
        hze hzeVar = new hze();
        zzb = hzeVar;
        yfe.k(hze.class, hzeVar);
    }

    public static /* synthetic */ void n(hze hzeVar, int i) {
        hzeVar.zzd |= 128;
        hzeVar.zzl = i;
    }

    public static /* synthetic */ void o(hze hzeVar, int i) {
        hzeVar.zzd |= 256;
        hzeVar.zzm = i;
    }

    public static /* synthetic */ void p(hze hzeVar, int i) {
        hzeVar.zzd |= 8;
        hzeVar.zzh = i;
    }

    public static /* synthetic */ void q(hze hzeVar, long j) {
        hzeVar.zzd |= 16;
        hzeVar.zzi = j;
    }

    public static /* synthetic */ void r(hze hzeVar, long j) {
        hzeVar.zzd |= 32;
        hzeVar.zzj = j;
    }

    public static /* synthetic */ void s(hze hzeVar) {
        hzeVar.zzd |= 512;
        hzeVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(hze hzeVar, String str) {
        str.getClass();
        hzeVar.zzd |= 4;
        hzeVar.zzg = str;
    }

    public static /* synthetic */ void u(hze hzeVar) {
        hzeVar.zzd |= 64;
        hzeVar.zzk = false;
    }

    public static /* synthetic */ void v(hze hzeVar) {
        hzeVar.zzd |= 1;
        hzeVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(hze hzeVar, String str) {
        hzeVar.zzd |= 2;
        hzeVar.zzf = str;
    }

    public static wye x() {
        return (wye) zzb.f();
    }

    @Override // yfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qoe(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new hze();
        }
        if (i2 == 4) {
            return new wye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
