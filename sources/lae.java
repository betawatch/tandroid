// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lae extends uwe {
    private static final lae zzl;
    private static volatile j5f zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        lae laeVar = new lae();
        zzl = laeVar;
        uwe.g(lae.class, laeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j5f, java.lang.Object] */
    @Override // uwe
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new lae();
            case 2:
                return new gae(zzl);
            case 3:
                return new y5f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", ice.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                j5f j5fVar2 = zzm;
                if (j5fVar2 != null) {
                    return j5fVar2;
                }
                synchronized (lae.class) {
                    j5f j5fVar3 = zzm;
                    j5fVar = j5fVar3;
                    if (j5fVar3 == null) {
                        ?? pweVar = new pwe();
                        zzm = pweVar;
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
