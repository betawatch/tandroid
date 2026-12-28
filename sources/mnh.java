// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mnh extends g4h {
    private static final mnh zzb;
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
        mnh mnhVar = new mnh();
        zzb = mnhVar;
        g4h.k(mnh.class, mnhVar);
    }

    public static /* synthetic */ void n(mnh mnhVar, int i) {
        mnhVar.zzd |= 128;
        mnhVar.zzl = i;
    }

    public static /* synthetic */ void o(mnh mnhVar, int i) {
        mnhVar.zzd |= 256;
        mnhVar.zzm = i;
    }

    public static /* synthetic */ void p(mnh mnhVar, int i) {
        mnhVar.zzd |= 8;
        mnhVar.zzh = i;
    }

    public static /* synthetic */ void q(mnh mnhVar, long j) {
        mnhVar.zzd |= 16;
        mnhVar.zzi = j;
    }

    public static /* synthetic */ void r(mnh mnhVar, long j) {
        mnhVar.zzd |= 32;
        mnhVar.zzj = j;
    }

    public static /* synthetic */ void s(mnh mnhVar) {
        mnhVar.zzd |= 512;
        mnhVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(mnh mnhVar, String str) {
        str.getClass();
        mnhVar.zzd |= 4;
        mnhVar.zzg = str;
    }

    public static /* synthetic */ void u(mnh mnhVar) {
        mnhVar.zzd |= 64;
        mnhVar.zzk = false;
    }

    public static /* synthetic */ void v(mnh mnhVar) {
        mnhVar.zzd |= 1;
        mnhVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(mnh mnhVar, String str) {
        mnhVar.zzd |= 2;
        mnhVar.zzf = str;
    }

    public static bnh x() {
        return (bnh) zzb.f();
    }

    @Override // g4h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wch(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new mnh();
        }
        if (i2 == 4) {
            return new bnh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
