// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class aee extends l0f {
    private static final aee zzd;
    private static volatile a9f zze;
    private i2f zzc = r9f.d;

    static {
        aee aeeVar = new aee();
        zzd = aeeVar;
        l0f.g(aee.class, aeeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new aee();
            case 2:
                return new xde(zzd);
            case 3:
                return new p9f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", see.class});
            case 4:
                return zzd;
            case 5:
                a9f a9fVar2 = zze;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (aee.class) {
                    a9f a9fVar3 = zze;
                    a9fVar = a9fVar3;
                    if (a9fVar3 == null) {
                        ?? g0fVar = new g0f();
                        zze = g0fVar;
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
