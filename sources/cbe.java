// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cbe extends uwe {
    private static final cbe zzh;
    private static volatile j5f zzi;
    private int zzc;
    private jae zzd;
    private int zze;
    private tae zzf;
    private iae zzg;

    static {
        cbe cbeVar = new cbe();
        zzh = cbeVar;
        uwe.g(cbe.class, cbeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new cbe();
            case 2:
                return new gae(zzh);
            case 3:
                return new y5f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                j5f j5fVar2 = zzi;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (cbe.class) {
                    j5f j5fVar3 = zzi;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zzi = pweVar;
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
