// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lge extends t2f {
    private static final lge zzl;
    private static volatile jbf zzm;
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
        lge lgeVar = new lge();
        zzl = lgeVar;
        t2f.g(lge.class, lgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, jbf] */
    @Override // t2f
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new lge();
            case 2:
                return new gge(zzl);
            case 3:
                return new ybf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", iie.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                jbf jbfVar2 = zzm;
                if (jbfVar2 != null) {
                    return jbfVar2;
                }
                synchronized (lge.class) {
                    jbf jbfVar3 = zzm;
                    jbfVar = jbfVar3;
                    if (jbfVar3 == null) {
                        ?? o2fVar = new o2f();
                        zzm = o2fVar;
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
