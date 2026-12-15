// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qhe extends h3f {
    private static final qhe zzh;
    private static volatile xbf zzi;
    private int zzc;
    private xge zzd;
    private int zze;
    private hhe zzf;
    private wge zzg;

    static {
        qhe qheVar = new qhe();
        zzh = qheVar;
        h3f.g(qhe.class, qheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, xbf] */
    @Override // h3f
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new qhe();
            case 2:
                return new uge(zzh);
            case 3:
                return new mcf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                xbf xbfVar2 = zzi;
                if (xbfVar2 != null) {
                    return xbfVar2;
                }
                synchronized (qhe.class) {
                    xbf xbfVar3 = zzi;
                    xbfVar = xbfVar3;
                    if (xbfVar3 == null) {
                        ?? c3fVar = new c3f();
                        zzi = c3fVar;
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
