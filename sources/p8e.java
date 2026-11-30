// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class p8e extends bve {
    private static final p8e zzd;
    private static volatile r3f zze;
    private ywe zzc = i4f.d;

    static {
        p8e p8eVar = new p8e();
        zzd = p8eVar;
        bve.g(p8e.class, p8eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r3f] */
    @Override // bve
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new p8e();
            case 2:
                return new m8e(zzd);
            case 3:
                return new g4f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", h9e.class});
            case 4:
                return zzd;
            case 5:
                r3f r3fVar2 = zze;
                if (r3fVar2 != null) {
                    return r3fVar2;
                }
                synchronized (p8e.class) {
                    r3f r3fVar3 = zze;
                    r3fVar = r3fVar3;
                    if (r3fVar3 == null) {
                        ?? wueVar = new wue();
                        zze = wueVar;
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
