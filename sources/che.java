// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class che extends t2f {
    private static final che zzh;
    private static volatile jbf zzi;
    private int zzc;
    private jge zzd;
    private int zze;
    private tge zzf;
    private ige zzg;

    static {
        che cheVar = new che();
        zzh = cheVar;
        t2f.g(che.class, cheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, jbf] */
    @Override // t2f
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new che();
            case 2:
                return new gge(zzh);
            case 3:
                return new ybf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                jbf jbfVar2 = zzi;
                if (jbfVar2 != null) {
                    return jbfVar2;
                }
                synchronized (che.class) {
                    jbf jbfVar3 = zzi;
                    jbfVar = jbfVar3;
                    if (jbfVar3 == null) {
                        ?? o2fVar = new o2f();
                        zzi = o2fVar;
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
