// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pee extends a1f {
    private static final h2f zzd = new pid((byte) 2);
    private static final pee zze;
    private static volatile q9f zzf;
    private m2f zzc = a1f.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [h2f, pid] */
    static {
        pee peeVar = new pee();
        zze = peeVar;
        a1f.g(pee.class, peeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, q9f] */
    @Override // a1f
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new pee();
            case 2:
                return new oee(zze);
            case 3:
                return new faf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", qge.h});
            case 4:
                return zze;
            case 5:
                q9f q9fVar2 = zzf;
                if (q9fVar2 != null) {
                    return q9fVar2;
                }
                synchronized (pee.class) {
                    q9f q9fVar3 = zzf;
                    q9fVar = q9fVar3;
                    if (q9fVar3 == null) {
                        ?? v0fVar = new v0f();
                        zzf = v0fVar;
                        q9fVar = v0fVar;
                    }
                }
                return q9fVar;
            case 6:
                return (byte) 1;
            default:
                t8d.b();
            case 7:
                return null;
        }
    }
}
