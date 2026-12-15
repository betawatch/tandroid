// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class phe extends h3f {
    private static final phe zzf;
    private static volatile xbf zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        phe pheVar = new phe();
        zzf = pheVar;
        h3f.g(phe.class, pheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, xbf] */
    @Override // h3f
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new phe();
            case 2:
                return new uge(zzf);
            case 3:
                return new mcf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                xbf xbfVar2 = zzg;
                if (xbfVar2 != null) {
                    return xbfVar2;
                }
                synchronized (phe.class) {
                    xbf xbfVar3 = zzg;
                    xbfVar = xbfVar3;
                    if (xbfVar3 == null) {
                        ?? c3fVar = new c3f();
                        zzg = c3fVar;
                        xbfVar = c3fVar;
                    }
                }
                return xbfVar;
            case 6:
                return (byte) 1;
            default:
                bbd.b();
            case 7:
                return null;
        }
    }
}
