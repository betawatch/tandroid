// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jge extends t2f {
    private static final jge zzd;
    private static volatile jbf zze;
    private q4f zzc = acf.d;

    static {
        jge jgeVar = new jge();
        zzd = jgeVar;
        t2f.g(jge.class, jgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, jbf] */
    @Override // t2f
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new jge();
            case 2:
                return new gge(zzd);
            case 3:
                return new ybf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", bhe.class});
            case 4:
                return zzd;
            case 5:
                jbf jbfVar2 = zze;
                if (jbfVar2 != null) {
                    return jbfVar2;
                }
                synchronized (jge.class) {
                    jbf jbfVar3 = zze;
                    jbfVar = jbfVar3;
                    if (jbfVar3 == null) {
                        ?? o2fVar = new o2f();
                        zze = o2fVar;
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
