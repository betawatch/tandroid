// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hge extends t2f {
    private static final a4f zzd = new jkd((byte) 2);
    private static final hge zze;
    private static volatile jbf zzf;
    private f4f zzc = t2f.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [a4f, jkd] */
    static {
        hge hgeVar = new hge();
        zze = hgeVar;
        t2f.g(hge.class, hgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, jbf] */
    @Override // t2f
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new hge();
            case 2:
                return new gge(zze);
            case 3:
                return new ybf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", iie.h});
            case 4:
                return zze;
            case 5:
                jbf jbfVar2 = zzf;
                if (jbfVar2 != null) {
                    return jbfVar2;
                }
                synchronized (hge.class) {
                    jbf jbfVar3 = zzf;
                    jbfVar = jbfVar3;
                    if (jbfVar3 == null) {
                        ?? o2fVar = new o2f();
                        zzf = o2fVar;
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
