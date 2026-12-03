// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cde extends uye {
    private static final cde zzf;
    private static volatile k7f zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        cde cdeVar = new cde();
        zzf = cdeVar;
        uye.g(cde.class, cdeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, k7f] */
    @Override // uye
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new cde();
            case 2:
                return new hce(zzf);
            case 3:
                return new z7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                k7f k7fVar2 = zzg;
                if (k7fVar2 != null) {
                    return k7fVar2;
                }
                synchronized (cde.class) {
                    k7f k7fVar3 = zzg;
                    k7fVar = k7fVar3;
                    if (k7fVar3 == null) {
                        ?? pyeVar = new pye();
                        zzg = pyeVar;
                        k7fVar = pyeVar;
                    }
                }
                return k7fVar;
            case 6:
                return (byte) 1;
            default:
                g7d.b();
            case 7:
                return null;
        }
    }
}
