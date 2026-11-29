// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class b9e extends nve {
    private static final uwe zzd = new bdd((byte) 2);
    private static final b9e zze;
    private static volatile d4f zzf;
    private zwe zzc = nve.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [bdd, uwe] */
    static {
        b9e b9eVar = new b9e();
        zze = b9eVar;
        nve.g(b9e.class, b9eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d4f, java.lang.Object] */
    @Override // nve
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new b9e();
            case 2:
                return new a9e(zze);
            case 3:
                return new s4f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", cbe.h});
            case 4:
                return zze;
            case 5:
                d4f d4fVar2 = zzf;
                if (d4fVar2 != null) {
                    return d4fVar2;
                }
                synchronized (b9e.class) {
                    d4f d4fVar3 = zzf;
                    d4fVar = d4fVar3;
                    if (d4fVar3 == null) {
                        ?? iveVar = new ive();
                        zzf = iveVar;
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
