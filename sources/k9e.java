// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k9e extends bve {
    private static final k9e zzi;
    private static volatile r3f zzj;
    private int zzc;
    private r8e zzd;
    private f9e zze;
    private b9e zzf;
    private int zzg;
    private boolean zzh;

    static {
        k9e k9eVar = new k9e();
        zzi = k9eVar;
        bve.g(k9e.class, k9eVar);
    }

    public static j9e k() {
        return (j9e) ((xue) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r3f] */
    @Override // bve
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new k9e();
            case 2:
                return new j9e(zzi);
            case 3:
                return new g4f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                r3f r3fVar2 = zzj;
                if (r3fVar2 != null) {
                    return r3fVar2;
                }
                synchronized (k9e.class) {
                    r3f r3fVar3 = zzj;
                    r3fVar = r3fVar3;
                    if (r3fVar3 == null) {
                        ?? wueVar = new wue();
                        zzj = wueVar;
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

    public final void j(b9e b9eVar) {
        this.zzf = b9eVar;
        this.zzc |= 4;
    }
}
