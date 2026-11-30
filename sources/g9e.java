// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class g9e extends bve {
    private static final g9e zzf;
    private static volatile r3f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        g9e g9eVar = new g9e();
        zzf = g9eVar;
        bve.g(g9e.class, g9eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r3f] */
    @Override // bve
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new g9e();
            case 2:
                return new m8e(zzf);
            case 3:
                return new g4f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                r3f r3fVar2 = zzg;
                if (r3fVar2 != null) {
                    return r3fVar2;
                }
                synchronized (g9e.class) {
                    r3f r3fVar3 = zzg;
                    r3fVar = r3fVar3;
                    if (r3fVar3 == null) {
                        ?? wueVar = new wue();
                        zzg = wueVar;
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
