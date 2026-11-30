// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jae extends uwe {
    private static final jae zzd;
    private static volatile j5f zze;
    private rye zzc = a6f.d;

    static {
        jae jaeVar = new jae();
        zzd = jaeVar;
        uwe.g(jae.class, jaeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new jae();
            case 2:
                return new gae(zzd);
            case 3:
                return new y5f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", bbe.class});
            case 4:
                return zzd;
            case 5:
                j5f j5fVar2 = zze;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (jae.class) {
                    j5f j5fVar3 = zze;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zze = pweVar;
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
