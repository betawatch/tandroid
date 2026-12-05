// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ree extends l0f {
    private static final ree zzf;
    private static volatile a9f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ree reeVar = new ree();
        zzf = reeVar;
        l0f.g(ree.class, reeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new ree();
            case 2:
                return new xde(zzf);
            case 3:
                return new p9f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                a9f a9fVar2 = zzg;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (ree.class) {
                    a9f a9fVar3 = zzg;
                    a9fVar = a9fVar3;
                    if (a9fVar3 == null) {
                        ?? g0fVar = new g0f();
                        zzg = g0fVar;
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
