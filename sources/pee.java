// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pee extends p0f {
    private static final pee zzj;
    private static volatile f9f zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        pee peeVar = new pee();
        zzj = peeVar;
        p0f.g(pee.class, peeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new pee();
            case 2:
                return new cee(zzj);
            case 3:
                return new u9f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                f9f f9fVar2 = zzk;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (pee.class) {
                    f9f f9fVar3 = zzk;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzk = k0fVar;
                        f9fVar = k0fVar;
                    }
                }
                return f9fVar;
            case 6:
                return (byte) 1;
            default:
                i8d.b();
            case 7:
                return null;
        }
    }
}
