// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tee extends l0f {
    private static final tee zzh;
    private static volatile a9f zzi;
    private int zzc;
    private aee zzd;
    private int zze;
    private kee zzf;
    private zde zzg;

    static {
        tee teeVar = new tee();
        zzh = teeVar;
        l0f.g(tee.class, teeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new tee();
            case 2:
                return new xde(zzh);
            case 3:
                return new p9f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                a9f a9fVar2 = zzi;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (tee.class) {
                    a9f a9fVar3 = zzi;
                    a9fVar = a9fVar3;
                    if (a9fVar3 == null) {
                        ?? g0fVar = new g0f();
                        zzi = g0fVar;
                        a9fVar = g0fVar;
                    }
                }
                return a9fVar;
            case 6:
                return (byte) 1;
            default:
                b8d.b();
            case 7:
                return null;
        }
    }
}
