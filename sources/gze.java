// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gze extends jbe {
    private static final gze zzb;
    private int zzd;
    private lse zze;
    private long zzf;

    static {
        gze gzeVar = new gze();
        zzb = gzeVar;
        jbe.k(gze.class, gzeVar);
    }

    public static /* synthetic */ void n(gze gzeVar, lse lseVar) {
        gzeVar.zze = lseVar;
        gzeVar.zzd |= 1;
    }

    public static /* synthetic */ void o(gze gzeVar, long j) {
        gzeVar.zzd |= 2;
        gzeVar.zzf = j;
    }

    public static vye p() {
        return (vye) zzb.f();
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new gze();
        }
        if (i2 == 4) {
            return new vye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
