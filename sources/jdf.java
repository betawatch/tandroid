// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jdf extends aof {
    private static final jdf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        jdf jdfVar = new jdf();
        zzb = jdfVar;
        aof.e(jdf.class, jdfVar);
    }

    public static hdf l() {
        return (hdf) zzb.j();
    }

    public static /* synthetic */ void m(jdf jdfVar, int i) {
        jdfVar.zzd |= 2;
        jdfVar.zzf = i;
    }

    public static /* synthetic */ void n(jdf jdfVar, int i) {
        jdfVar.zzd |= 4;
        jdfVar.zzg = i;
    }

    public static /* synthetic */ void o(jdf jdfVar, int i) {
        jdfVar.zzd |= 8;
        jdfVar.zzh = i;
    }

    public static /* synthetic */ void p(jdf jdfVar, int i) {
        jdfVar.zzd |= 16;
        jdfVar.zzi = i;
    }

    public static /* synthetic */ void q(jdf jdfVar, int i) {
        jdfVar.zze = i - 1;
        jdfVar.zzd |= 1;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", hof.y, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new jdf();
        }
        if (i2 == 4) {
            return new hdf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
