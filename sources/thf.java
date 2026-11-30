// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class thf extends aof {
    private static final thf zzb;
    private int zzd;
    private long zze;
    private gof zzf;
    private gof zzg;

    static {
        thf thfVar = new thf();
        zzb = thfVar;
        aof.e(thf.class, thfVar);
    }

    public thf() {
        epf epfVar = epf.d;
        this.zzf = epfVar;
        this.zzg = epfVar;
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new thf();
        }
        if (i2 == 4) {
            return new bie(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
