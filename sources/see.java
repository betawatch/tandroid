// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class see extends l0f {
    private static final see zzf;
    private static volatile a9f zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        see seeVar = new see();
        zzf = seeVar;
        l0f.g(see.class, seeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new see();
            case 2:
                return new xde(zzf);
            case 3:
                return new p9f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                a9f a9fVar2 = zzg;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (see.class) {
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
