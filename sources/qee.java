// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qee extends a1f {
    private static final qee zzg;
    private static volatile q9f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        qee qeeVar = new qee();
        zzg = qeeVar;
        a1f.g(qee.class, qeeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, q9f] */
    @Override // a1f
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new qee();
            case 2:
                return new oee(zzg);
            case 3:
                return new faf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", qge.h, "zze", qge.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                q9f q9fVar2 = zzh;
                if (q9fVar2 != null) {
                    return q9fVar2;
                }
                synchronized (qee.class) {
                    q9f q9fVar3 = zzh;
                    q9fVar = q9fVar3;
                    if (q9fVar3 == null) {
                        ?? v0fVar = new v0f();
                        zzh = v0fVar;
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
