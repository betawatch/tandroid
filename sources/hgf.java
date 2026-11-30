// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hgf extends aof {
    private static final hgf zzb;
    private int zzd;
    private int zze;

    static {
        hgf hgfVar = new hgf();
        zzb = hgfVar;
        aof.e(hgf.class, hgfVar);
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", obf.s});
        }
        if (i2 == 3) {
            return new hgf();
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
