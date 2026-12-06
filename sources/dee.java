// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dee extends p0f {
    private static final w1f zzd = new eid((byte) 2);
    private static final dee zze;
    private static volatile f9f zzf;
    private b2f zzc = p0f.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [eid, w1f] */
    static {
        dee deeVar = new dee();
        zze = deeVar;
        p0f.g(dee.class, deeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new dee();
            case 2:
                return new cee(zze);
            case 3:
                return new u9f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", ege.h});
            case 4:
                return zze;
            case 5:
                f9f f9fVar2 = zzf;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (dee.class) {
                    f9f f9fVar3 = zzf;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzf = k0fVar;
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
