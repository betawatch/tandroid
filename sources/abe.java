// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class abe extends uwe {
    private static final abe zzf;
    private static volatile j5f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        abe abeVar = new abe();
        zzf = abeVar;
        uwe.g(abe.class, abeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new abe();
            case 2:
                return new gae(zzf);
            case 3:
                return new y5f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                j5f j5fVar2 = zzg;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (abe.class) {
                    j5f j5fVar3 = zzg;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zzg = pweVar;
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
