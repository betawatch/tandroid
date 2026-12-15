// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ahe extends t2f {
    private static final ahe zzf;
    private static volatile jbf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ahe aheVar = new ahe();
        zzf = aheVar;
        t2f.g(ahe.class, aheVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, jbf] */
    @Override // t2f
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new ahe();
            case 2:
                return new gge(zzf);
            case 3:
                return new ybf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                jbf jbfVar2 = zzg;
                if (jbfVar2 != null) {
                    return jbfVar2;
                }
                synchronized (ahe.class) {
                    jbf jbfVar3 = zzg;
                    jbfVar = jbfVar3;
                    if (jbfVar3 == null) {
                        ?? o2fVar = new o2f();
                        zzg = o2fVar;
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
