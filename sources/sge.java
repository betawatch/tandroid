// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sge extends t2f {
    private static final sge zzj;
    private static volatile jbf zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        sge sgeVar = new sge();
        zzj = sgeVar;
        t2f.g(sge.class, sgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, jbf] */
    @Override // t2f
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new sge();
            case 2:
                return new gge(zzj);
            case 3:
                return new ybf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", iie.f, "zze", iie.e, "zzf", iie.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                jbf jbfVar2 = zzk;
                if (jbfVar2 != null) {
                    return jbfVar2;
                }
                synchronized (sge.class) {
                    jbf jbfVar3 = zzk;
                    jbfVar = jbfVar3;
                    if (jbfVar3 == null) {
                        ?? o2fVar = new o2f();
                        zzk = o2fVar;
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
