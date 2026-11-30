// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uff extends aof {
    private static final uff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private iof zzh = wpf.d;

    static {
        uff uffVar = new uff();
        zzb = uffVar;
        aof.e(uff.class, uffVar);
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", sff.class});
        }
        if (i2 == 3) {
            return new uff();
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
