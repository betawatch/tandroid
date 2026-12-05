// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qee extends l0f {
    private static final qee zzj;
    private static volatile a9f zzk;
    private int zzc;
    private long zze;
    private wde zzf;
    private jee zzh;
    private yde zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        qee qeeVar = new qee();
        zzj = qeeVar;
        l0f.g(qee.class, qeeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new qee();
            case 2:
                return new xde(zzj);
            case 3:
                return new p9f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                a9f a9fVar2 = zzk;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (qee.class) {
                    a9f a9fVar3 = zzk;
                    a9fVar = a9fVar3;
                    if (a9fVar3 == null) {
                        ?? g0fVar = new g0f();
                        zzk = g0fVar;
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
