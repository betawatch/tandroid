// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c9e extends nve {
    private static final c9e zzg;
    private static volatile d4f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        c9e c9eVar = new c9e();
        zzg = c9eVar;
        nve.g(c9e.class, c9eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d4f, java.lang.Object] */
    @Override // nve
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new c9e();
            case 2:
                return new a9e(zzg);
            case 3:
                return new s4f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", cbe.h, "zze", cbe.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                d4f d4fVar2 = zzh;
                if (d4fVar2 != null) {
                    return d4fVar2;
                }
                synchronized (c9e.class) {
                    d4f d4fVar3 = zzh;
                    d4fVar = d4fVar3;
                    if (d4fVar3 == null) {
                        ?? iveVar = new ive();
                        zzh = iveVar;
                        d4fVar = iveVar;
                    }
                }
                return d4fVar;
            case 6:
                return (byte) 1;
            default:
                w3d.b();
            case 7:
                return null;
        }
    }
}
