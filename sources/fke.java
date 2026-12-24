// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fke extends p6f {
    private static final fke zzg;
    private static volatile fff zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        fke fkeVar = new fke();
        zzg = fkeVar;
        p6f.g(fke.class, fkeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new fke();
            case 2:
                return new dke(zzg);
            case 3:
                return new uff(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", fme.h, "zze", fme.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                fff fffVar2 = zzh;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (fke.class) {
                    fff fffVar3 = zzh;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zzh = k6fVar;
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
