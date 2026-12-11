// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hfe extends a1f {
    private static final hfe zzj;
    private static volatile q9f zzk;
    private int zzc;
    private long zze;
    private nee zzf;
    private afe zzh;
    private pee zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        hfe hfeVar = new hfe();
        zzj = hfeVar;
        a1f.g(hfe.class, hfeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, q9f] */
    @Override // a1f
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new hfe();
            case 2:
                return new oee(zzj);
            case 3:
                return new faf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                q9f q9fVar2 = zzk;
                if (q9fVar2 != null) {
                    return q9fVar2;
                }
                synchronized (hfe.class) {
                    q9f q9fVar3 = zzk;
                    q9fVar = q9fVar3;
                    if (q9fVar3 == null) {
                        ?? v0fVar = new v0f();
                        zzk = v0fVar;
                        q9fVar = v0fVar;
                    }
                }
                return q9fVar;
            case 6:
                return (byte) 1;
            default:
                t8d.b();
            case 7:
                return null;
        }
    }
}
