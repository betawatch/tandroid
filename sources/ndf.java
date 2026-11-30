// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ndf extends aof {
    private static final ndf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ndf ndfVar = new ndf();
        zzb = ndfVar;
        aof.e(ndf.class, ndfVar);
    }

    public static ldf l() {
        return (ldf) zzb.j();
    }

    public static /* synthetic */ void m(ndf ndfVar, int i) {
        ndfVar.zzd |= 2;
        ndfVar.zzf = i;
    }

    public static /* synthetic */ void n(ndf ndfVar, int i) {
        ndfVar.zzd |= 4;
        ndfVar.zzg = i;
    }

    public static /* synthetic */ void o(ndf ndfVar, boolean z) {
        ndfVar.zzd |= 8;
        ndfVar.zzh = z;
    }

    public static /* synthetic */ void p(ndf ndfVar, int i) {
        ndfVar.zze = i - 1;
        ndfVar.zzd |= 1;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", ak2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new ndf();
        }
        if (i2 == 4) {
            return new ldf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
