// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kfe extends a1f {
    private static final kfe zzh;
    private static volatile q9f zzi;
    private int zzc;
    private ree zzd;
    private int zze;
    private bfe zzf;
    private qee zzg;

    static {
        kfe kfeVar = new kfe();
        zzh = kfeVar;
        a1f.g(kfe.class, kfeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, q9f] */
    @Override // a1f
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new kfe();
            case 2:
                return new oee(zzh);
            case 3:
                return new faf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                q9f q9fVar2 = zzi;
                if (q9fVar2 != null) {
                    return q9fVar2;
                }
                synchronized (kfe.class) {
                    q9f q9fVar3 = zzi;
                    q9fVar = q9fVar3;
                    if (q9fVar3 == null) {
                        ?? v0fVar = new v0f();
                        zzi = v0fVar;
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
