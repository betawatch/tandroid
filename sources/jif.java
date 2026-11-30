// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jif extends aof {
    private static final jif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        jif jifVar = new jif();
        zzb = jifVar;
        aof.e(jif.class, jifVar);
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", uef.w, "zzg"});
        }
        if (i2 == 3) {
            return new jif();
        }
        if (i2 == 4) {
            return new bif(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
