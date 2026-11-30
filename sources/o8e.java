// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class o8e extends bve {
    private static final o8e zzg;
    private static volatile r3f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        o8e o8eVar = new o8e();
        zzg = o8eVar;
        bve.g(o8e.class, o8eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r3f] */
    @Override // bve
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new o8e();
            case 2:
                return new m8e(zzg);
            case 3:
                return new g4f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", oae.h, "zze", oae.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                r3f r3fVar2 = zzh;
                if (r3fVar2 != null) {
                    return r3fVar2;
                }
                synchronized (o8e.class) {
                    r3f r3fVar3 = zzh;
                    r3fVar = r3fVar3;
                    if (r3fVar3 == null) {
                        ?? wueVar = new wue();
                        zzh = wueVar;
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
