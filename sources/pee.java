// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pee extends l0f {
    private static final pee zzi;
    private static volatile a9f zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        pee peeVar = new pee();
        zzi = peeVar;
        l0f.g(pee.class, peeVar);
    }

    public static oee j() {
        return (oee) ((h0f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new pee();
            case 2:
                return new oee(zzi);
            case 3:
                return new p9f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", zfe.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                a9f a9fVar2 = zzj;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (pee.class) {
                    a9f a9fVar3 = zzj;
                    a9fVar = a9fVar3;
                    if (a9fVar3 == null) {
                        ?? g0fVar = new g0f();
                        zzj = g0fVar;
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

    public final void k(long j) {
        this.zzc |= 2;
        this.zze = j;
    }

    public final void l(long j) {
        this.zzc |= 4;
        this.zzf = j;
    }

    public final void m(long j) {
        this.zzc |= 8;
        this.zzg = j;
    }

    public final void n(long j) {
        this.zzc |= 16;
        this.zzh = j;
    }
}
