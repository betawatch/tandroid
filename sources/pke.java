// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class pke extends p6f {
    private static final pke zzj;
    private static volatile fff zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        pke pkeVar = new pke();
        zzj = pkeVar;
        p6f.g(pke.class, pkeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new pke();
            case 2:
                return new dke(zzj);
            case 3:
                return new uff(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", fme.f, "zze", fme.e, "zzf", fme.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                fff fffVar2 = zzk;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (pke.class) {
                    fff fffVar3 = zzk;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zzk = k6fVar;
                        fffVar = k6fVar;
                    }
                }
                return fffVar;
            case 6:
                return (byte) 1;
            default:
                hed.b();
            case 7:
                return null;
        }
    }
}
