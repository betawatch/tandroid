// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class i9e extends bve {
    private static final i9e zzh;
    private static volatile r3f zzi;
    private int zzc;
    private p8e zzd;
    private int zze;
    private z8e zzf;
    private o8e zzg;

    static {
        i9e i9eVar = new i9e();
        zzh = i9eVar;
        bve.g(i9e.class, i9eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r3f] */
    @Override // bve
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new i9e();
            case 2:
                return new m8e(zzh);
            case 3:
                return new g4f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                r3f r3fVar2 = zzi;
                if (r3fVar2 != null) {
                    return r3fVar2;
                }
                synchronized (i9e.class) {
                    r3f r3fVar3 = zzi;
                    r3fVar = r3fVar3;
                    if (r3fVar3 == null) {
                        ?? wueVar = new wue();
                        zzi = wueVar;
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
