// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ife extends a1f {
    private static final ife zzf;
    private static volatile q9f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ife ifeVar = new ife();
        zzf = ifeVar;
        a1f.g(ife.class, ifeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, q9f] */
    @Override // a1f
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new ife();
            case 2:
                return new oee(zzf);
            case 3:
                return new faf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                q9f q9fVar2 = zzg;
                if (q9fVar2 != null) {
                    return q9fVar2;
                }
                synchronized (ife.class) {
                    q9f q9fVar3 = zzg;
                    q9fVar = q9fVar3;
                    if (q9fVar3 == null) {
                        ?? v0fVar = new v0f();
                        zzg = v0fVar;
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
