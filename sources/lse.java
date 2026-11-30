// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lse extends jbe {
    private static final lse zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        lse lseVar = new lse();
        zzb = lseVar;
        jbe.k(lse.class, lseVar);
    }

    public static /* synthetic */ void n(lse lseVar, String str) {
        lseVar.zzd |= 8;
        lseVar.zzh = str;
    }

    public static /* synthetic */ void o(lse lseVar, String str) {
        str.getClass();
        lseVar.zzd |= 2;
        lseVar.zzf = str;
    }

    public static /* synthetic */ void p(lse lseVar, int i) {
        lseVar.zzd |= 16;
        lseVar.zzi = i;
    }

    public static void q(lse lseVar, int i) {
        lseVar.zzg = irb.e(i);
        lseVar.zzd |= 4;
    }

    public static /* synthetic */ void r(lse lseVar, int i) {
        lseVar.zzd |= 1;
        lseVar.zze = i;
    }

    public static sre s() {
        return (sre) zzb.f();
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", e0e.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new lse();
        }
        if (i2 == 4) {
            return new sre(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
