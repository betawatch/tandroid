// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class m9e extends nve {
    private static final m9e zzj;
    private static volatile d4f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        m9e m9eVar = new m9e();
        zzj = m9eVar;
        nve.g(m9e.class, m9eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d4f, java.lang.Object] */
    @Override // nve
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new m9e();
            case 2:
                return new a9e(zzj);
            case 3:
                return new s4f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", cbe.f, "zze", cbe.e, "zzf", cbe.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                d4f d4fVar2 = zzk;
                if (d4fVar2 != null) {
                    return d4fVar2;
                }
                synchronized (m9e.class) {
                    d4f d4fVar3 = zzk;
                    d4fVar = d4fVar3;
                    if (d4fVar3 == null) {
                        ?? iveVar = new ive();
                        zzk = iveVar;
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
