// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ige extends t2f {
    private static final ige zzg;
    private static volatile jbf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        ige igeVar = new ige();
        zzg = igeVar;
        t2f.g(ige.class, igeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, jbf] */
    @Override // t2f
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new ige();
            case 2:
                return new gge(zzg);
            case 3:
                return new ybf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", iie.h, "zze", iie.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                jbf jbfVar2 = zzh;
                if (jbfVar2 != null) {
                    return jbfVar2;
                }
                synchronized (ige.class) {
                    jbf jbfVar3 = zzh;
                    jbfVar = jbfVar3;
                    if (jbfVar3 == null) {
                        ?? o2fVar = new o2f();
                        zzh = o2fVar;
                        jbfVar = o2fVar;
                    }
                }
                return jbfVar;
            case 6:
                return (byte) 1;
            default:
                oad.b();
            case 7:
                return null;
        }
    }
}
