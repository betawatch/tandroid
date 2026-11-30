// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class iae extends uwe {
    private static final iae zzg;
    private static volatile j5f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        iae iaeVar = new iae();
        zzg = iaeVar;
        uwe.g(iae.class, iaeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new iae();
            case 2:
                return new gae(zzg);
            case 3:
                return new y5f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", ice.h, "zze", ice.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                j5f j5fVar2 = zzh;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (iae.class) {
                    j5f j5fVar3 = zzh;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zzh = pweVar;
                        j5fVar = pweVar;
                    }
                }
                return j5fVar;
            case 6:
                return (byte) 1;
            default:
                p4d.b();
            case 7:
                return null;
        }
    }
}
