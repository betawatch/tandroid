// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sue extends jbe {
    private static final sue zzb;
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
        sue sueVar = new sue();
        zzb = sueVar;
        jbe.k(sue.class, sueVar);
    }

    public static /* synthetic */ void n(sue sueVar, int i) {
        sueVar.zzd |= 128;
        sueVar.zzl = i;
    }

    public static /* synthetic */ void o(sue sueVar, int i) {
        sueVar.zzd |= 256;
        sueVar.zzm = i;
    }

    public static /* synthetic */ void p(sue sueVar, int i) {
        sueVar.zzd |= 8;
        sueVar.zzh = i;
    }

    public static /* synthetic */ void q(sue sueVar, long j) {
        sueVar.zzd |= 16;
        sueVar.zzi = j;
    }

    public static /* synthetic */ void r(sue sueVar, long j) {
        sueVar.zzd |= 32;
        sueVar.zzj = j;
    }

    public static /* synthetic */ void s(sue sueVar) {
        sueVar.zzd |= 512;
        sueVar.zzn = 772604006L;
    }

    public static /* synthetic */ void t(sue sueVar, String str) {
        str.getClass();
        sueVar.zzd |= 4;
        sueVar.zzg = str;
    }

    public static /* synthetic */ void u(sue sueVar) {
        sueVar.zzd |= 64;
        sueVar.zzk = false;
    }

    public static /* synthetic */ void v(sue sueVar) {
        sueVar.zzd |= 1;
        sueVar.zze = "8.0.0";
    }

    public static /* synthetic */ void w(sue sueVar, String str) {
        sueVar.zzd |= 2;
        sueVar.zzf = str;
    }

    public static hue x() {
        return (hue) zzb.f();
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new sue();
        }
        if (i2 == 4) {
            return new hue(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
