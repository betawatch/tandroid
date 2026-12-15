// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tge extends f3f {
    private static final m4f zzd = new ukd((byte) 2);
    private static final tge zze;
    private static volatile vbf zzf;
    private r4f zzc = f3f.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [m4f, ukd] */
    static {
        tge tgeVar = new tge();
        zze = tgeVar;
        f3f.g(tge.class, tgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, vbf] */
    @Override // f3f
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new tge();
            case 2:
                return new sge(zze);
            case 3:
                return new kcf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", uie.h});
            case 4:
                return zze;
            case 5:
                vbf vbfVar2 = zzf;
                if (vbfVar2 != null) {
                    return vbfVar2;
                }
                synchronized (tge.class) {
                    vbf vbfVar3 = zzf;
                    vbfVar = vbfVar3;
                    if (vbfVar3 == null) {
                        ?? a3fVar = new a3f();
                        zzf = a3fVar;
                        vbfVar = a3fVar;
                    }
                }
                return vbfVar;
            case 6:
                return (byte) 1;
            default:
                zad.b();
            case 7:
                return null;
        }
    }
}
