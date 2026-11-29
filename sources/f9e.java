// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f9e extends nve {
    private static final f9e zzl;
    private static volatile d4f zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        f9e f9eVar = new f9e();
        zzl = f9eVar;
        nve.g(f9e.class, f9eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d4f, java.lang.Object] */
    @Override // nve
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new f9e();
            case 2:
                return new a9e(zzl);
            case 3:
                return new s4f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", cbe.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                d4f d4fVar2 = zzm;
                if (d4fVar2 != null) {
                    return d4fVar2;
                }
                synchronized (f9e.class) {
                    d4f d4fVar3 = zzm;
                    d4fVar = d4fVar3;
                    if (d4fVar3 == null) {
                        ?? iveVar = new ive();
                        zzm = iveVar;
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
