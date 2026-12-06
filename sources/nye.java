// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nye extends ffe {
    private static final nye zzb;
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
        nye nyeVar = new nye();
        zzb = nyeVar;
        ffe.k(nye.class, nyeVar);
    }

    public static /* synthetic */ void n(nye nyeVar, int i) {
        nyeVar.zzd |= 128;
        nyeVar.zzl = i;
    }

    public static /* synthetic */ void o(nye nyeVar, int i) {
        nyeVar.zzd |= 256;
        nyeVar.zzm = i;
    }

    public static /* synthetic */ void p(nye nyeVar, int i) {
        nyeVar.zzd |= 8;
        nyeVar.zzh = i;
    }

    public static /* synthetic */ void q(nye nyeVar, long j) {
        nyeVar.zzd |= 16;
        nyeVar.zzi = j;
    }

    public static /* synthetic */ void r(nye nyeVar, long j) {
        nyeVar.zzd |= 32;
        nyeVar.zzj = j;
    }

    public static /* synthetic */ void s(nye nyeVar) {
        nyeVar.zzd |= 512;
        nyeVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(nye nyeVar, String str) {
        str.getClass();
        nyeVar.zzd |= 4;
        nyeVar.zzg = str;
    }

    public static /* synthetic */ void u(nye nyeVar) {
        nyeVar.zzd |= 64;
        nyeVar.zzk = false;
    }

    public static /* synthetic */ void v(nye nyeVar) {
        nyeVar.zzd |= 1;
        nyeVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(nye nyeVar, String str) {
        nyeVar.zzd |= 2;
        nyeVar.zzf = str;
    }

    public static cye x() {
        return (cye) zzb.f();
    }

    @Override // ffe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xne(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new nye();
        }
        if (i2 == 4) {
            return new cye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
