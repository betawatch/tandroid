// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class n8e extends bve {
    private static final iwe zzd = new pcd((byte) 2);
    private static final n8e zze;
    private static volatile r3f zzf;
    private nwe zzc = bve.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [iwe, pcd] */
    static {
        n8e n8eVar = new n8e();
        zze = n8eVar;
        bve.g(n8e.class, n8eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r3f] */
    @Override // bve
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new n8e();
            case 2:
                return new m8e(zze);
            case 3:
                return new g4f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", oae.h});
            case 4:
                return zze;
            case 5:
                r3f r3fVar2 = zzf;
                if (r3fVar2 != null) {
                    return r3fVar2;
                }
                synchronized (n8e.class) {
                    r3f r3fVar3 = zzf;
                    r3fVar = r3fVar3;
                    if (r3fVar3 == null) {
                        ?? wueVar = new wue();
                        zzf = wueVar;
                        r3fVar = wueVar;
                    }
                }
                return r3fVar;
            case 6:
                return (byte) 1;
            default:
                m6d.a();
            case 7:
                return null;
        }
    }
}
