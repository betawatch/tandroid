// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ree extends a1f {
    private static final ree zzd;
    private static volatile q9f zze;
    private x2f zzc = haf.d;

    static {
        ree reeVar = new ree();
        zzd = reeVar;
        a1f.g(ree.class, reeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, q9f] */
    @Override // a1f
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new ree();
            case 2:
                return new oee(zzd);
            case 3:
                return new faf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", jfe.class});
            case 4:
                return zzd;
            case 5:
                q9f q9fVar2 = zze;
                if (q9fVar2 != null) {
                    return q9fVar2;
                }
                synchronized (ree.class) {
                    q9f q9fVar3 = zze;
                    q9fVar = q9fVar3;
                    if (q9fVar3 == null) {
                        ?? v0fVar = new v0f();
                        zze = v0fVar;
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
