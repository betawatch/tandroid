// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d9e extends nve {
    private static final d9e zzd;
    private static volatile d4f zze;
    private kxe zzc = u4f.d;

    static {
        d9e d9eVar = new d9e();
        zzd = d9eVar;
        nve.g(d9e.class, d9eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d4f, java.lang.Object] */
    @Override // nve
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new d9e();
            case 2:
                return new a9e(zzd);
            case 3:
                return new s4f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", v9e.class});
            case 4:
                return zzd;
            case 5:
                d4f d4fVar2 = zze;
                if (d4fVar2 != null) {
                    return d4fVar2;
                }
                synchronized (d9e.class) {
                    d4f d4fVar3 = zze;
                    d4fVar = d4fVar3;
                    if (d4fVar3 == null) {
                        ?? iveVar = new ive();
                        zze = iveVar;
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
