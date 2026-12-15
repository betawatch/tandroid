// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ehe extends t2f {
    private static final ehe zzi;
    private static volatile jbf zzj;
    private int zzc;
    private lge zzd;
    private zge zze;
    private vge zzf;
    private int zzg;
    private boolean zzh;

    static {
        ehe eheVar = new ehe();
        zzi = eheVar;
        t2f.g(ehe.class, eheVar);
    }

    public static dhe k() {
        return (dhe) ((p2f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, jbf] */
    @Override // t2f
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new ehe();
            case 2:
                return new dhe(zzi);
            case 3:
                return new ybf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                jbf jbfVar2 = zzj;
                if (jbfVar2 != null) {
                    return jbfVar2;
                }
                synchronized (ehe.class) {
                    jbf jbfVar3 = zzj;
                    jbfVar = jbfVar3;
                    if (jbfVar3 == null) {
                        ?? o2fVar = new o2f();
                        zzj = o2fVar;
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

    public final void j(vge vgeVar) {
        this.zzf = vgeVar;
        this.zzc |= 4;
    }
}
