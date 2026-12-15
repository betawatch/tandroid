// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nhe extends h3f {
    private static final nhe zzj;
    private static volatile xbf zzk;
    private int zzc;
    private long zze;
    private tge zzf;
    private ghe zzh;
    private vge zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        nhe nheVar = new nhe();
        zzj = nheVar;
        h3f.g(nhe.class, nheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, xbf] */
    @Override // h3f
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new nhe();
            case 2:
                return new uge(zzj);
            case 3:
                return new mcf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                xbf xbfVar2 = zzk;
                if (xbfVar2 != null) {
                    return xbfVar2;
                }
                synchronized (nhe.class) {
                    xbf xbfVar3 = zzk;
                    xbfVar = xbfVar3;
                    if (xbfVar3 == null) {
                        ?? c3fVar = new c3f();
                        zzk = c3fVar;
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
