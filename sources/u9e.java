// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class u9e extends nve {
    private static final u9e zzf;
    private static volatile d4f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        u9e u9eVar = new u9e();
        zzf = u9eVar;
        nve.g(u9e.class, u9eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d4f, java.lang.Object] */
    @Override // nve
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new u9e();
            case 2:
                return new a9e(zzf);
            case 3:
                return new s4f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                d4f d4fVar2 = zzg;
                if (d4fVar2 != null) {
                    return d4fVar2;
                }
                synchronized (u9e.class) {
                    d4f d4fVar3 = zzg;
                    d4fVar = d4fVar3;
                    if (d4fVar3 == null) {
                        ?? iveVar = new ive();
                        zzg = iveVar;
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
