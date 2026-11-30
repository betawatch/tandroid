// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hae extends uwe {
    private static final bye zzd = new hed((byte) 2);
    private static final hae zze;
    private static volatile j5f zzf;
    private gye zzc = uwe.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [bye, hed] */
    static {
        hae haeVar = new hae();
        zze = haeVar;
        uwe.g(hae.class, haeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new hae();
            case 2:
                return new gae(zze);
            case 3:
                return new y5f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", ice.h});
            case 4:
                return zze;
            case 5:
                j5f j5fVar2 = zzf;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (hae.class) {
                    j5f j5fVar3 = zzf;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zzf = pweVar;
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
